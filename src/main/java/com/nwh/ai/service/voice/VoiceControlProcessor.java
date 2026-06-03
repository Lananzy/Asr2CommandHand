package com.nwh.ai.service.voice;

import cn.hutool.core.util.IdUtil;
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
import com.nwh.product.dao.YjPrivilegeProductMapper;
import com.nwh.product.entity.YjPrivilegeProduct;
import com.nwh.product.entity.YjPrivilegeProductExample;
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
    @Autowired
    YjPrivilegeProductMapper yjPrivilegeProductMapper;
    @PostConstruct
    void init() {
        commandHandlers.put("PAGE_JUMP", pageJumpHandler);
        commandHandlers.put("DATA_QUERY", dataQueryHandler);
        commandHandlers.put("KB_QUERY", kBQueryHandler);
        loadCommandVectors();
    }

    public void loadCommandVectors() {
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

        YjPrivilegeProductExample yjPrivilegeProductExample = new YjPrivilegeProductExample();
        yjPrivilegeProductExample.createCriteria().andIdNotIn(List.of(1L,2L)).andRoutingUrlIsNotNull();
        List<YjPrivilegeProduct> yjPrivilegeProducts = yjPrivilegeProductMapper.selectByExample(yjPrivilegeProductExample);
        List<AiChatRag> aiChatRags=new ArrayList<>();
        yjPrivilegeProducts.forEach(e -> {
            aiChatRags.add(new AiChatRag(IdUtil.fastUUID(), "PAGE_JUMP","","", "打开"+e.getName(), e.getRoutingUrl()));
            aiChatRags.add(new AiChatRag(IdUtil.fastUUID(), "PAGE_JUMP","","", "跳转"+e.getName(), e.getRoutingUrl()));
            aiChatRags.add(new AiChatRag(IdUtil.fastUUID(), "PAGE_JUMP","","", "打开"+e.getName()+"页面", e.getRoutingUrl()));
            aiChatRags.add(new AiChatRag(IdUtil.fastUUID(), "PAGE_JUMP","","", "跳转"+e.getName()+"界面", e.getRoutingUrl()));

        });
        List<AiChatRag> list = aiChatRagMapper.selectByExample(new AiChatRagExample());
        aiChatRags.addAll(list);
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
        if (!(voiceInput.contains("打开") || voiceInput.contains("跳转") || voiceInput.contains("进入") || voiceInput.contains("界面") || voiceInput.contains("页面"))){
            ResponseEntity responseEntity=new ResponseEntity();
            responseEntity.setType("KB_QUERY");
            responseEntity.setCode("1");
            responseEntity.setMessage(voiceInput);
            responseEntity.setData(voiceInput);
            return responseEntity;
        }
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
                if (match.score() > 0.95) {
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
                    if (!refinedMatches.isEmpty() && refinedMatches.get(0).score() > 0.90) {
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
        return text.replaceAll("^(请|帮我|能不能|查看|打开|跳转)", "").trim();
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