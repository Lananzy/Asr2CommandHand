package com.nwh.ai.service.rag;

import cn.hutool.core.bean.BeanUtil;
import com.nwh.framework.attachment.entity.AttachmentContent;
import com.nwh.framework.attachment.service.AttachmentContentService;
import com.nwh.framework.util.response.ResponseCode;
import com.nwh.minio.service.UploadMinioService;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentParser;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.loader.UrlDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Slf4j
@Component
public class RagServiceImpl implements RagService {
    @Autowired
    private AttachmentContentService attachmentService;
    @Autowired
    private UploadMinioService minioService;
    private final DocumentParser parser = new ApacheTikaDocumentParser();
    private final Map<String, EmbeddingStore<TextSegment>> namespaceStores = new ConcurrentHashMap<>();
    @Autowired
    private EmbeddingModel embeddingModel;
    @Autowired
    private EmbeddingStore<TextSegment> embeddingStore;

    @Override
    public String importDocuments(MultipartFile[] files, int chunkSize, int maxOverlap) {
        if (files == null || files.length == 0) {
            return ResponseCode.FAIL;
        }

        List<Document> documents = new ArrayList<>();
        for (MultipartFile file : files) {
            try {
                String originalFilename = file.getOriginalFilename();
                Document document = parser.parse(file.getInputStream());
                document.metadata().put("fileName", originalFilename);
                document.metadata().put("type", "KB_QUERY");
                documents.add(document);
            } catch (Exception e) {
                log.error("处理上传文件失败: {}", e.getMessage());
            }
        }

        return processDocuments(documents, "default", chunkSize, maxOverlap);
    }

    @Override
    public String importDocuments(String[] urls, int chunkSize, int maxOverlap) {
        if (urls == null || urls.length == 0) {
            return ResponseCode.FAIL;
        }

        List<Document> documents = new ArrayList<>();
        for (String url : urls) {
            try {
                Document document = UrlDocumentLoader.load(url, parser);
                document.metadata().put("url", url);
                document.metadata().put("type", "KB_QUERY");
                documents.add(document);
            } catch (Exception e) {
                log.error("网络解析文件失败:url={}", url, e);
            }
        }

        return processDocuments(documents, "default", chunkSize, maxOverlap);
    }

    @Override
    public String importDocumentsFromMinio(Long[] attachmentIds, int chunkSize, int maxOverlap) {
        if (attachmentIds == null || attachmentIds.length == 0) {
            return ResponseCode.FAIL;
        }

        List<Document> documents = new ArrayList<>();

        for (Long attachmentId : attachmentIds) {
            List<AttachmentContent> ats = attachmentService.getAttachmentContentByAttachId(attachmentId);
            if (CollectionUtils.isEmpty(ats)) {
                log.warn("未找到附件ID对应的内容: {}", attachmentId);
                continue;
            }

            for (AttachmentContent content : ats) {
                try (InputStream inputStream = minioService.download("attach", content.getUrl())) {
                    Document document = parser.parse(inputStream);
                    document.metadata().put("fileName", content.getName());
                    document.metadata().put("type", "KB_QUERY");
                    documents.add(document);
                } catch (Exception ex) {
                    log.error("Minio文件转文档失败: url={}", content.getUrl(), ex);
                }
            }
        }

        return processDocuments(documents, "default", chunkSize, maxOverlap);
    }

    /**
     * 处理多个文档的辅助方法
     */
    private String processDocuments(List<Document> documents, String namespace, int chunkSize, int maxOverlap) {
        if (CollectionUtils.isEmpty(documents)) {
            log.warn("没有有效的文档需要处理");
            return ResponseCode.FAIL;
        }

        // 使用递归分割器，更适合各种文档类型
        DocumentSplitter splitter = DocumentSplitters.recursive(chunkSize, maxOverlap);
        List<TextSegment> textSegments = splitter.splitAll(documents);
        //给每个TextSegment添加元数据
        textSegments.forEach(textSegment -> {
            textSegment.metadata().put("type", "KB_QUERY");
            textSegment.metadata().put("fileName", textSegment.metadata().getString("fileName"));
        });
        return storeSegmentsInNamespace(textSegments, namespace);
    }

    /**
     * 将文本块存储到向量数据库
     */
    private String storeSegmentsInNamespace(List<TextSegment> segments, String namespace) {
        if (CollectionUtils.isEmpty(segments)) {
            log.warn("没有有效的文本片段需要存储");
            return ResponseCode.FAIL;
        }

        EmbeddingStore<TextSegment> store = getNamespaceStore(namespace);
        int batchSize = 100; // 每批处理100条数据

        try {
            for (int i = 0; i < segments.size(); i += batchSize) {
                int end = Math.min(i + batchSize, segments.size());
                List<TextSegment> batch = segments.subList(i, end);

                // 并行计算嵌入向量以提高性能
                List<Embedding> embeddings = batch.parallelStream()
                        .map(segment -> embeddingModel.embed(segment).content())
                        .collect(Collectors.toList());

                store.addAll(embeddings, batch); // 分批写入
            }

            return ResponseCode.SUCCESS;
        } catch (Exception e) {
            log.error("存储向量失败", e);
            return ResponseCode.FAIL;
        }
    }

    /**
     * 获取或创建命名空间对应的向量存储
     */
    private EmbeddingStore<TextSegment> getNamespaceStore(String namespace) {
        return namespaceStores.computeIfAbsent(namespace, k -> {
            // 克隆默认存储或创建新的实例
            return Objects.requireNonNullElseGet(embeddingStore, InMemoryEmbeddingStore::new);
        });
    }
}