package com.nwh.ai.config;

import com.nwh.ai.service.chat.CustomAssistant;

import dev.langchain4j.community.store.embedding.redis.RedisEmbeddingStore;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.chat.StreamingChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.model.ollama.OllamaStreamingChatModel;
import dev.langchain4j.rag.DefaultRetrievalAugmentor;
import dev.langchain4j.rag.RetrievalAugmentor;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStore;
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
                .maxMessages(3)
                .chatMemoryStore(userChatMemoryStore)
                .build();
        return chatMemoryProvider;
    }

    @Bean
    public RedisEmbeddingStore embeddingStore(){
        RedisEmbeddingStore embeddingStore = RedisEmbeddingStore.builder()
                .host("10.71.5.50")
                .port(6379)
                .password(null)
                .dimension(embeddingModel().dimension())
                .build();
        return embeddingStore;
    }


    @Bean
    public InMemoryEmbeddingStore<TextSegment> inMemoryEmbeddingStore() {
        // 本地向量存储
        return new InMemoryEmbeddingStore<>();
    }

    @Bean
    public ContentRetriever contentRetriever(){
        return EmbeddingStoreContentRetriever.builder()
                .embeddingStore(inMemoryEmbeddingStore())
                .embeddingModel(embeddingModel())
                .maxResults(10)  //  相似度匹配
                .minScore(0.7)
                .build();
    }
    @Bean
    public RetrievalAugmentor retrievalAugmentor(){
        return DefaultRetrievalAugmentor.builder()
                .contentRetriever(contentRetriever())
                //.contentInjector(contentInjector)
                .build();
    }

}