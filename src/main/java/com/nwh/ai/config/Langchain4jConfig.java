package com.nwh.ai.config;

import com.clickhouse.data.ClickHouseDataType;
import com.nwh.ai.service.chat.CustomAssistant;
import dev.langchain4j.community.store.embedding.clickhouse.ClickHouseEmbeddingStore;
import dev.langchain4j.community.store.embedding.clickhouse.ClickHouseSettings;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.chat.StreamingChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.model.ollama.OllamaStreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class Langchain4jConfig {
    @Autowired
    private UserChatMemoryStore userChatMemoryStore;
    @Bean
    public StreamingChatLanguageModel streamingChatLanguageModel() {
        OllamaStreamingChatModel model = OllamaStreamingChatModel.builder()
                .baseUrl("http://10.71.6.15:11434")
                .modelName("deepseek-r1:32b")
                .temperature(0.5)
                .build();
        return model;
    }
    @Bean
    public ChatLanguageModel chatLanguageModel() {
        return OllamaChatModel.builder()
                .baseUrl("http://10.71.6.15:11434")
                .modelName("deepseek-r1:32b")
                .temperature(0.5)
                .build();
    }
    @Bean
    public OllamaEmbeddingModel embeddingModel() {
        return OllamaEmbeddingModel.builder()
                .baseUrl("http://10.71.6.15:11434")
                .modelName("nomic-embed-text")
                .build();
    }
    @Bean
    public CustomAssistant assistant() {
        return AiServices.builder(CustomAssistant.class)
                .chatLanguageModel(chatLanguageModel())
                .chatMemoryProvider(chatMemoryProvider())
                .contentRetriever(contentRetriever())
                .build();
    }
    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        ChatMemoryProvider chatMemoryProvider = memoryId -> MessageWindowChatMemory.builder()
                .id(memoryId)
                .maxMessages(10)
                .chatMemoryStore(userChatMemoryStore)
                .build();
        return chatMemoryProvider;
    }

    @Bean
    public ContentRetriever contentRetriever(){
        return EmbeddingStoreContentRetriever.builder()
                .embeddingStore(new InMemoryEmbeddingStore<>())
                .embeddingModel(embeddingModel())
                .maxResults(3)
                // maxResults 也可以根据查询动态指定
                .dynamicMaxResults(query -> 3)
                .minScore(0.75)
                // minScore 也可以根据查询动态指定
                .dynamicMinScore(query -> 0.75)
                .build();
    }



    @Bean
    public ClickHouseEmbeddingStore embeddingStore() {
        // 将元数据键映射到 ClickHouse 数据类型
        Map<String, ClickHouseDataType> metadataTypeMap = new HashMap<>();

        ClickHouseSettings settings = ClickHouseSettings.builder()
                .url("http://10.71.5.57:8123")
                .table("langchain4j_table")
                .username("default")
                .password("")
                .dimension(embeddingModel().dimension())
                .metadataTypeMap(metadataTypeMap)
                .build();
        ClickHouseEmbeddingStore embeddingStore = ClickHouseEmbeddingStore.builder()
                .settings(settings)
                // 添加向量索引参数配置
                .build();

        return embeddingStore;
    }
}