package com.nwh.ai.service.voice;

import com.google.common.collect.ImmutableCollection;
import com.nwh.ai.dao.AiChatRagMapper;
import com.nwh.ai.entity.AiChatRag;
import com.nwh.ai.entity.AiChatRagExample;
import com.nwh.ai.service.command.CommandHandler;
import com.nwh.ai.service.command.DataQueryHandler;
import com.nwh.ai.service.command.KBQueryHandler;
import com.nwh.ai.service.command.PageJumpHandler;
import com.nwh.framework.base.BaseService;
import com.nwh.framework.util.response.ResponseCode;
import com.nwh.framework.util.response.ResponseEntity;
//import dev.langchain4j.community.store.embedding.redis.RedisEmbeddingStore;
import dev.langchain4j.data.document.Metadata;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import jakarta.annotation.PostConstruct;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class VoiceControlProcessor extends BaseService {
    @Autowired
    private EmbeddingModel embeddingModel ;
    @Autowired
    private EmbeddingStore embeddingStore;
    @Autowired
    private InMemoryEmbeddingStore<TextSegment> inMemoryEmbeddingStore;
    private static final Map<String, CommandHandler> commandHandlers = new HashMap<>();
    @Autowired
    private KBQueryHandler kBQueryHandler;
    @Autowired
    private PageJumpHandler pageJumpHandler;
    @Autowired
    private DataQueryHandler dataQueryHandler;
    @Autowired
    AiChatRagMapper aiChatRagMapper;
    @PostConstruct
    void init() {
        commandHandlers.put("PAGE_JUMP", pageJumpHandler);
        commandHandlers.put("DATA_QUERY", dataQueryHandler);
        commandHandlers.put("KB_QUERY", kBQueryHandler);
        loadCommandVectors();
    }

    private void loadCommandVectors() {
        ////todo 这里只是写来做测试  后面需要从表里面查数据来更新 命令向量 这里只是为了去模拟
        ////页面跳转命令
        //addVector("打开项管界面", "PAGE_JUMP", "/dxdsapi/123");
        //addVector("打开5D智能项管", "PAGE_JUMP", "/dxdsapi/234");
        //addVector("打开项目管理系统", "PAGE_JUMP", "/dxdsapi/345");
        //addVector("切换数字孪生界面", "PAGE_JUMP", "/dxdsapi/123");
        //addVector("进入5D项管", "PAGE_JUMP", "/dxdsapi/234");
        //addVector("查看土石方页面", "PAGE_JUMP", "/dxdsapi/345");
        //addVector("跳转土石方系统总览", "PAGE_JUMP", "/dxdsapi/123");
        //addVector("切换土石方界面", "PAGE_JUMP", "/dxdsapi/234");
        //addVector("项管系统", "PAGE_JUMP", "/dxdsapi/345");
        //addVector("当前发电量", "DATA_QUERY", "select * from sx_gk_file limit 10");
        //addVector("2号机组运行状态", "DATA_QUERY", "select * from sx_gk_file limit 10");
        // 知识库查询
        addVector("知识库查询", "KB_QUERY", "");
        addVector("查询知识库", "KB_QUERY", "");
        addVector("是什么", "KB_QUERY", "");
        addVector("为什么", "KB_QUERY", "");
        addVector("有哪些", "KB_QUERY", "");
        addVector("介绍一下", "KB_QUERY", "");
        addVector("规范", "KB_QUERY", "");
        addVector("流程", "KB_QUERY", "");
        addVector("是多少", "KB_QUERY", "");
        List<AiChatRag> aiChatRags = aiChatRagMapper.selectByExample(new AiChatRagExample());
        aiChatRags.forEach(e -> {
            addVector(e.getTextSegment(), e.getType(), e.getFinalTarget());
        });
        System.out.println("初始化命令向量库");
    }


    public void addVector(String commandKey, String commandType, String target) {
        try {
            //todo  把命令转化为向量存进命令向量库里面 主要是为了做语选命令分发
            Metadata metadata = Metadata.metadata("text", commandKey)
                    .put("type", commandType)
                    .put("target", target);
            TextSegment segment = TextSegment.textSegment(commandKey, metadata);
            inMemoryEmbeddingStore.add(embeddingModel.embed(segment.text()).content(), segment);
        } catch (Exception e) {
            throw new RuntimeException("向量添加失败：" + commandKey, e);
        }
    }

    public ResponseEntity processVoiceCommand(String voiceInput,Long memoryId) {
        try {
            //todo  这一次匹配从命令向量库进行匹配  完善  匹配过后再从命令库去进行匹配 如果是知识查询混合大模型查询  再走 KB_QUERY去查询
            // 先拿内存做
            //向量匹配主流程
            Embedding queryEmbed = embeddingModel.embed(voiceInput).content();
            List<EmbeddingMatch<TextSegment>> matches = inMemoryEmbeddingStore.search(
                    EmbeddingSearchRequest.builder()
                            .queryEmbedding(queryEmbed)
                            .maxResults(1)
                            .build()
            ).matches();
            Metadata metadata = new Metadata();

            if (!matches.isEmpty()) {
                EmbeddingMatch<TextSegment> match = matches.get(0);
                if (match.score() > 0.9) {
                    // 高置信度匹配，直接获取元数据
                    metadata = match.embedded().metadata();
                } else {
                    // 低置信度匹配，正则预处理后二次匹配
                    String processedText = preprocessWithRegex(voiceInput);
                    Embedding processedEmbed = embeddingModel.embed(processedText).content();
                    List<EmbeddingMatch<TextSegment>> refinedMatches = inMemoryEmbeddingStore.search(
                            EmbeddingSearchRequest.builder()
                                    .queryEmbedding(processedEmbed)
                                    .maxResults(1)
                                    .build()
                    ).matches();
                    if (!refinedMatches.isEmpty() && refinedMatches.get(0).score() > 0.7) {
                        metadata = refinedMatches.get(0).embedded().metadata();
                    }
                }
            }
            metadata.put("memoryId",memoryId);
            return executeCommand(metadata, voiceInput);
        } catch (Exception e) {
            System.out.println(e.getStackTrace());
            ResponseEntity responseEntity = new ResponseEntity();
            responseEntity.setCode(ResponseCode.FAIL);
            responseEntity.setMessage("处理异常: " + e.getMessage());
            return responseEntity;
        }
    }

    private String preprocessWithRegex(String text) {
        return text.replaceAll("^(请|帮我|能不能|查看|打开|跳转至|切换|跳转|进入)", "").trim();
    }

    private ResponseEntity executeCommand(Metadata metadata, String voiceInput) {
        String type = metadata.getString("type");
        if (StringUtils.isEmpty(type))
            type = "KB_QUERY";
        CommandHandler handler = commandHandlers.get(type);
        ResponseEntity responseEntity = new ResponseEntity();
        if (handler == null) {
            responseEntity.setCode("0");
            responseEntity.setMessage("不支持的命令类型");
            return responseEntity;
        }
        return handler.execute(metadata, voiceInput);
    }

}