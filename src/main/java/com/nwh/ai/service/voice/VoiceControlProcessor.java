package com.nwh.ai.service.voice;

import com.nwh.ai.service.command.CommandHandler;
import com.nwh.ai.service.command.DataQueryHandler;
import com.nwh.ai.service.command.KBQueryHandler;
import com.nwh.ai.service.command.PageJumpHandler;
import com.nwh.framework.util.response.ResponseCode;
import com.nwh.framework.util.response.ResponseEntity;
import dev.langchain4j.community.store.embedding.clickhouse.ClickHouseEmbeddingStore;
import dev.langchain4j.data.document.Metadata;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class VoiceControlProcessor {
    private static final OllamaEmbeddingModel embeddingModel = OllamaEmbeddingModel.builder()
            .baseUrl("http://10.71.6.15:11434")
            .modelName("nomic-embed-text")
            .build();
    @Autowired
    private ClickHouseEmbeddingStore embeddingStore;
    private static final Map<String, CommandHandler> commandHandlers = new HashMap<>();


    static {
        // 加载向量库
        //loadCommandVectors();
        // 初始化命令处理器
        initCommandHandlers();
    }

    //private static void loadCommandVectors() {
    //    // 页面跳转命令
    //    addVector("打开项管界面", "PAGE_JUMP", "/dxdsapi/123");
    //    addVector("打开5D智能项管", "PAGE_JUMP", "/dxdsapi/234");
    //    addVector("打开项目管理系统", "PAGE_JUMP", "/dxdsapi/345");
    //    addVector("切换数字孪生界面", "PAGE_JUMP", "/dxdsapi/123");
    //    addVector("进入5D项管", "PAGE_JUMP", "/dxdsapi/234");
    //    addVector("查看土石方页面", "PAGE_JUMP", "/dxdsapi/345");
    //    addVector("跳转土石方系统总览", "PAGE_JUMP", "/dxdsapi/123");
    //    addVector("切换土石方界面", "PAGE_JUMP", "/dxdsapi/234");
    //    addVector("项管系统", "PAGE_JUMP", "/dxdsapi/345");
    //    // 数据查询命令
    //    addVector("当前发电量", "DATA_QUERY", "select * from sx_gk_file limit 10");
    //    addVector("2号机组运行状态", "DATA_QUERY", "select * from sx_gk_file limit 10");
    //    // 知识库查询
    //    addVector("知识库查询", "KB_QUERY", "");
    //    addVector("查询知识库", "KB_QUERY", "");
    //    addVector("是什么", "KB_QUERY", "");
    //    addVector("为什么", "KB_QUERY", "");
    //    addVector("有哪些", "KB_QUERY", "");
    //    addVector("介绍一下", "KB_QUERY", "");
    //    addVector("规范", "KB_QUERY", "");
    //    addVector("流程", "KB_QUERY", "");
    //}



    private static void initCommandHandlers() {
        commandHandlers.put("PAGE_JUMP", new PageJumpHandler());
        commandHandlers.put("DATA_QUERY", new DataQueryHandler());
        commandHandlers.put("KB_QUERY", new KBQueryHandler());
    }

    public ResponseEntity processVoiceCommand(String voiceInput) {
        try {
            // 向量匹配主流程
            Embedding queryEmbed = embeddingModel.embed(voiceInput).content();
            List<EmbeddingMatch<TextSegment>> matches = embeddingStore.search(
                    EmbeddingSearchRequest.builder()
                            .queryEmbedding(queryEmbed)
                            .maxResults(1)
                            .build()
            ).matches();

            Metadata metadata=  new Metadata();
            if (!matches.isEmpty()) {
                EmbeddingMatch<TextSegment> match = matches.get(0);
                if (match.score() > 0.9) {
                    // 高置信度匹配，直接获取元数据
                    metadata = match.embedded().metadata();
                } else {
                    // 低置信度匹配，正则预处理后二次匹配
                    String processedText = preprocessWithRegex(voiceInput);
                    Embedding processedEmbed = embeddingModel.embed(processedText).content();
                    List<EmbeddingMatch<TextSegment>> refinedMatches = embeddingStore.search(
                            EmbeddingSearchRequest.builder()
                                    .queryEmbedding(processedEmbed)
                                    .maxResults(1)
                                    .build()
                    ).matches();
                    if (!refinedMatches.isEmpty() && refinedMatches.get(0).score() > 0.8) {
                        metadata=refinedMatches.get(0).embedded().metadata();
                    }
                }
            }
            return executeCommand(metadata, voiceInput);
        } catch (Exception e) {
            ResponseEntity responseEntity= new ResponseEntity();
            responseEntity.setCode(ResponseCode.FAIL);
            responseEntity.setMessage("处理异常: " + e.getMessage());
            return responseEntity;
        }
    }

    private String preprocessWithRegex(String text) {
        return text.replaceAll("^(请|帮我|能不能|查看|打开|跳转至|切换|跳转|进入)", "").trim();
    }
    private ResponseEntity executeCommand(Metadata metadata, String voiceInput) {
        CommandHandler handler = commandHandlers.get(metadata.getString("type"));
        ResponseEntity responseEntity=new ResponseEntity();
        if (handler == null) {
            responseEntity.setCode("0");
            responseEntity.setMessage("不支持的命令类型");
            return responseEntity;
        }
        return handler.execute(metadata, voiceInput);
    }

}