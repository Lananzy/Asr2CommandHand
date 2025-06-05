package com.nwh.ai.service.rag;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.ListUtil;
import com.nwh.framework.attachment.entity.AttachmentContent;
import com.nwh.framework.attachment.service.AttachmentContentService;
import com.nwh.framework.util.response.ResponseCode;
import com.nwh.minio.service.UploadMinioService;
import dev.langchain4j.community.store.embedding.redis.RedisEmbeddingStore;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentParser;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.loader.UrlDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.select.QueryParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import com.nwh.framework.util.response.ResponseEntity;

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
    private OllamaEmbeddingModel embeddingModel;
    @Autowired
    private ContentRetriever contentRetriever;
    private QueryParser queryParser;
    @Autowired
    private RedisEmbeddingStore embeddingStore;
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private InMemoryEmbeddingStore<TextSegment> inMemoryEmbeddingStore;

    @Override
    public String importDocuments(MultipartFile[] files, int chunkSize, int maxOverlap) {
        List<Document> documents = new ArrayList<>();
        for (MultipartFile file : files) {
            try {
                String originalFilename = file.getOriginalFilename();
                Document document = parser.parse(file.getInputStream());
                document.metadata().put("fileName", originalFilename);

                documents.add(document);
            } catch (Exception e) {
                log.error("序列化失败", e);
            }
        }
        try {
            processDocuments(documents, "default", chunkSize, maxOverlap);
        } catch (Exception e) {
            log.error("序列化失败", e);
            return ResponseCode.FAIL;
        }
        return ResponseCode.SUCCESS;
    }

    @Override
    public String importDocuments(String[] urls, int chunkSize, int maxOverlap) {
        List<Document> documents = new ArrayList<>();
        for (String url : urls) {
            try {
                Document document = UrlDocumentLoader.load(url, parser);

                documents.add(document);
            } catch (Exception e) {
                log.error("网络解析文件失败:url={}", url);
            }
        }
        return processDocuments(documents, "default", chunkSize, maxOverlap);
    }

    @Override
    public String importDocumentsFromMinio(Long[] attachmentIds, int chunkSize, int maxOverlap) {
        if (BeanUtil.isEmpty(attachmentIds))
            return ResponseCode.FAIL;
        List<String> urls = new ArrayList<>();

        for (Long attachmentId : attachmentIds) {
            List<AttachmentContent> ats = attachmentService.getAttachmentContentByAttachId(attachmentId);
            List<String> usrList = ats.stream().map(AttachmentContent::getUrl).collect(Collectors.toList());
            urls.addAll(usrList);
        }
        List<Document> documents = new ArrayList<>();
        urls.forEach(e -> {
            InputStream attachFileStream = minioService.download("attach", e);
            try {
                documents.add(parser.parse(attachFileStream));
            } catch (Exception ex) {
                log.error("Minio文件转文档失败:{}", e);
            }
        });

        return processDocuments(documents, "default", chunkSize, maxOverlap);
    }

    /**
     * 处理多个文档的辅助方法
     */
    private String processDocuments(List<Document> documents, String namespace, int chunkSize, int maxOverlap) {
        if (CollectionUtils.isEmpty(documents))
            return ResponseCode.FAIL;
        documents.forEach(e->{
            e.metadata().put("type", "KB_QUERY");
        });
        DocumentSplitter splitter = DocumentSplitters.recursive(chunkSize, maxOverlap);
        List<TextSegment> textSegments = splitter.splitAll(documents);
        //给每个TextSegment添加元数据
        textSegments.forEach(textSegment -> {
            textSegment.metadata().put("fileName", textSegment.metadata().getString("fileName"));
        });
        return storeSegmentsInNamespace(textSegments, namespace);
    }

    /**
     * 将文本块存储到向量数据库
     */
    private String storeSegmentsInNamespace(List<TextSegment> segments, String namespace) {
        EmbeddingStore<TextSegment> store = getNamespaceStore(namespace);
        int batchSize = 100; // 每批处理 100 条数据
        for (int i = 0; i < segments.size(); i += batchSize) {
            int end = Math.min(i + batchSize, segments.size());
            List<TextSegment> batch = segments.subList(i, end);
            List<Embedding> embeddings = batch.stream()
                    .map(segment -> embeddingModel.embed(segment).content())
                    .collect(Collectors.toList());
            store.addAll(embeddings, batch); // 分批写入
        }
        return ResponseCode.SUCCESS;
    }
    /**
     * 获取或创建命名空间对应的向量存储
     */
    private EmbeddingStore<TextSegment> getNamespaceStore(String namespace) {
        return namespaceStores.computeIfAbsent(namespace, k -> inMemoryEmbeddingStore);
    }


}
