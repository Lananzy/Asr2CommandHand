package com.nwh.ai.service.rag;

import org.springframework.web.multipart.MultipartFile;

public interface RagService {
    String importDocuments(MultipartFile[] file, int chunkSize, int maxOverlap);

    String importDocuments(String[] urls, int chunkSize, int maxOverlap);

    String importDocumentsFromMinio(Long[] attachmentIds, int chunkSize, int maxOverlap);

}
