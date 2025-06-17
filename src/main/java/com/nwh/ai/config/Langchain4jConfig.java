package com.nwh.ai.config;

import com.nwh.ai.service.chat.CustomAssistant;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.experimental.rag.content.retriever.sql.SqlDatabaseContentRetriever;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.chat.StreamingChatLanguageModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15q.BgeSmallEnV15QuantizedEmbeddingModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaStreamingChatModel;
import dev.langchain4j.rag.DefaultRetrievalAugmentor;
import dev.langchain4j.rag.RetrievalAugmentor;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;


import dev.langchain4j.store.embedding.milvus.MilvusEmbeddingStore;
import io.milvus.client.MilvusServiceClient;
import io.milvus.common.clientenum.ConsistencyLevelEnum;
import io.milvus.param.ConnectParam;
import io.milvus.param.IndexType;
import io.milvus.param.MetricType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;


@Configuration
public class Langchain4jConfig {
    @Autowired
    private UserChatMemoryStore userChatMemoryStore;
    @Autowired
    private DataSource dataSource;

    @Bean
    public StreamingChatLanguageModel streamingChatLanguageModel() {
        OllamaStreamingChatModel model = OllamaStreamingChatModel.builder()
                .baseUrl("http://10.71.6.15:11434")
                .modelName("deepseek-r1:32b")
                .temperature(0.7)
                .build();
        return model;
    }

    //不在使用  使用流式模型
    @Bean
    public ChatLanguageModel chatLanguageModel() {
        return OllamaChatModel.builder()
                .baseUrl("http://10.71.6.15:11434")
                .modelName("deepseek-r1:32b")
                .temperature(0.8)
                .build();
    }

    @Bean
    public EmbeddingModel embeddingModel() {
        return new BgeSmallEnV15QuantizedEmbeddingModel();
        //return OllamaEmbeddingModel.builder()
        //        .baseUrl("http://172.168.10.90:11723")
        //        .modelName("nomic-embed-text")
        //        .build();
    }

    @Bean
    public CustomAssistant assistant() {
        return AiServices.builder(CustomAssistant.class)
                .streamingChatLanguageModel(streamingChatLanguageModel())
                .chatMemoryProvider(chatMemoryProvider())
                .contentRetriever(contentRetriever())
                .retrievalAugmentor(retrievalAugmentor())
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
    public MilvusEmbeddingStore embeddingStore() {
        MilvusServiceClient customMilvusClient = new MilvusServiceClient(
                ConnectParam.newBuilder()
                        .withHost("172.168.10.76")
                        .withPort(19530)
                        .build()
        );
        MilvusEmbeddingStore store = MilvusEmbeddingStore.builder()
                .milvusClient(customMilvusClient)          // 使用现有的 Milvus 客户端
                .collectionName("nwh")                     // 集合名称
                .dimension(embeddingModel().dimension())   // 向量维度
                .indexType(IndexType.FLAT)                 // 索引类型
                .metricType(MetricType.COSINE)             // 度量类型
                .consistencyLevel(ConsistencyLevelEnum.EVENTUALLY)  // 一致性级别
                //.autoFlushOnInsert(true)                 // 不要开这个 开这个容易把grpc速率冲爆
                .idFieldName("id")                         // ID 字段名称
                .textFieldName("text")                     // 文本字段名称
                .metadataFieldName("metadata")             // 元数据字段名称
                .vectorFieldName("vector")                 // 向量字段名称
                .build();
        return store;
    }


    @Bean
    public InMemoryEmbeddingStore<TextSegment> inMemoryEmbeddingStore() {
        return new InMemoryEmbeddingStore<>();
    }

    @Bean
    public ContentRetriever contentRetriever() {
        //ContentRetriever contentRetriever = SqlDatabaseContentRetriever.builder()
        //        .dataSource(dataSource)
        //        .chatLanguageModel(chatLanguageModel())
        //        .build();
        EmbeddingStoreContentRetriever build = EmbeddingStoreContentRetriever.builder()
                .embeddingStore(embeddingStore())
                .embeddingModel(embeddingModel())
                .maxResults(3)  //  相似度匹配
                .minScore(0.8)
                .build();
        return build;
    }

    @Bean
    public RetrievalAugmentor retrievalAugmentor() {
        return DefaultRetrievalAugmentor.builder().contentRetriever(contentRetriever())
                //.contentInjector(contentInjector)
                .build();
    }
}