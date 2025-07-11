package com.nwh.ai.controller;

import com.nwh.ai.service.rag.RagService;
import com.nwh.framework.util.response.ResponseEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/Ai/DocumentsRag")
@ApiResponse(description = "文件转向量服务")
public class TextRagController {
    @Autowired
    private RagService ragService;

    @Operation(summary = "从文件导入向量")
    @PostMapping("/importDocuments")
    public ResponseEntity<Object> importDocuments(@RequestParam("files") MultipartFile[] files, @RequestParam(value = "chunkSize", defaultValue = "512") int chunkSize, @RequestParam(value = "maxOverlap", defaultValue = "256") int maxOverlap) {
        ResponseEntity<Object> response = new ResponseEntity<>();
        response.setCode(ragService.importDocuments(files, chunkSize, maxOverlap));
        return response;
    }

    @Operation(summary = "从url数组导入向量导入文档切分向量")
    @PostMapping(value = "/importPublicDocuments", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Object> importPublicDocuments(@RequestParam("urls") String[] urls, @RequestParam(value = "chunkSize", defaultValue = "512") int chunkSize, @RequestParam(value = "maxOverlap", defaultValue = "256") int maxOverlap) {
        ResponseEntity<Object> response = new ResponseEntity<>();
        response.setCode(ragService.importDocuments(urls, chunkSize, maxOverlap));
        return response;
    }

    @Operation(summary = "从文件夹id数组导入文档切分向量")
    @PostMapping(value = "/importAttachDocuments", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Object> importAttachDocuments(@RequestParam("attachmentIds") Long[] attachmentIds, @RequestParam(value = "chunkSize", defaultValue = "512") int chunkSize, @RequestParam(value = "maxOverlap", defaultValue = "256") int maxOverlap) {
        ResponseEntity<Object> response = new ResponseEntity<>();
        response.setCode(ragService.importDocumentsFromMinio(attachmentIds, chunkSize, maxOverlap));
        return response;
    }

}