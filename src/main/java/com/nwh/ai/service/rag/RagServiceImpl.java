package com.nwh.ai.service.rag;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.ListUtil;
import com.nwh.framework.attachment.entity.AttachmentContent;
import com.nwh.framework.attachment.service.AttachmentContentService;
import com.nwh.framework.util.response.ResponseCode;
import com.nwh.minio.service.UploadMinioService;
import dev.langchain4j.community.store.embedding.clickhouse.ClickHouseEmbeddingStore;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentParser;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.loader.UrlDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.select.QueryParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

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
    private ClickHouseEmbeddingStore embeddingStore;

    @Override
    public String importDocuments(MultipartFile file, int chunkSize, int maxOverlap) {
        try {
            Document document = parser.parse(file.getInputStream());
            return processDocuments(ListUtil.of(document), "default", chunkSize, maxOverlap);
        } catch (Exception e) {
            log.error("序列号化失败", e);
            return ResponseCode.FAIL;
        }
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
            List<String> usrList = ats.stream().map(AttachmentContent::getUrl).toList();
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
        DocumentSplitter splitter = DocumentSplitters.recursive(chunkSize, maxOverlap);
        List<TextSegment> textSegments = splitter.splitAll(documents);
        //给每个TextSegment添加元数据
        textSegments.forEach(textSegment -> {
            textSegment.metadata().put("fileName", textSegment.metadata().getString(Document.FILE_NAME));
        });
        return storeSegmentsInNamespace(textSegments, namespace);
    }

    /**
     * 将文本块存储到向量数据库
     */
    private String storeSegmentsInNamespace(List<TextSegment> segments, String namespace) {
        EmbeddingStore<TextSegment> store = getNamespaceStore(namespace);
        try {
            for (TextSegment segment : segments) {
                var embedding = embeddingModel.embed(segment).content();
                store.add(embedding, segment);
            }
        } catch (Exception e) {
            log.error("向量添加失败: {}", namespace, e);
            return ResponseCode.FAIL;
        }
        return ResponseCode.SUCCESS;
    }

    /**
     * 获取或创建命名空间对应的向量存储
     */
    private EmbeddingStore<TextSegment> getNamespaceStore(String namespace) {
        return namespaceStores.computeIfAbsent(namespace, k -> embeddingStore);
    }


}
