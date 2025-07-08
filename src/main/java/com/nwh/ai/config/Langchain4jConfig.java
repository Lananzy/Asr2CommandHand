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
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
@EnableConfigurationProperties({Langchain4jConfig.OllamaConfig.class, Langchain4jConfig.MilvusConfig.class})
public class Langchain4jConfig {

    @Autowired
    private UserChatMemoryStore userChatMemoryStore;

    @Autowired
    private DataSource dataSource;

    @Autowired
    private OllamaConfig ollamaConfig;

    @Autowired
    private MilvusConfig milvusConfig;

    @Bean
    public StreamingChatLanguageModel streamingChatLanguageModel() {
        OllamaStreamingChatModel model = OllamaStreamingChatModel.builder()
                .baseUrl(ollamaConfig.getBaseUrl())
                .modelName(ollamaConfig.getModelName())
                .temperature(ollamaConfig.getStreamingTemperature())
                .build();
        return model;
    }

    //不再使用  使用流式模型
    @Bean
    public ChatLanguageModel chatLanguageModel() {
        return OllamaChatModel.builder()
                .baseUrl(ollamaConfig.getBaseUrl())
                .modelName(ollamaConfig.getModelName())
                .temperature(ollamaConfig.getTemperature())
                .build();
    }

    @Bean
    public EmbeddingModel embeddingModel() {
        return new BgeSmallEnV15QuantizedEmbeddingModel();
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
                        .withHost(milvusConfig.getHost())
                        .withPort(milvusConfig.getPort())
                        .build()
        );
        MilvusEmbeddingStore store = MilvusEmbeddingStore.builder()
                .milvusClient(customMilvusClient)          // 使用现有的 Milvus 客户端
                .collectionName(milvusConfig.getCollectionName())                     // 集合名称
                .dimension(embeddingModel().dimension())   // 向量维度
                .indexType(IndexType.FLAT)                 // 索引类型
                .metricType(MetricType.COSINE)             // 度量类型
                .consistencyLevel(ConsistencyLevelEnum.EVENTUALLY)  // 一致性级别
                .idFieldName(milvusConfig.getIdFieldName())                         // ID 字段名称
                .textFieldName(milvusConfig.getTextFieldName())                     // 文本字段名称
                .metadataFieldName(milvusConfig.getMetadataFieldName())             // 元数据字段名称
                .vectorFieldName(milvusConfig.getVectorFieldName())                 // 向量字段名称
                .build();
        return store;
    }

    @Bean
    public InMemoryEmbeddingStore<TextSegment> inMemoryEmbeddingStore() {
        return new InMemoryEmbeddingStore<>();
    }

    @Bean
    public ContentRetriever contentRetriever() {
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
        return DefaultRetrievalAugmentor.builder().contentRetriever(contentRetriever()).build();
    }

    @ConfigurationProperties(prefix = "ollama")
    public static class OllamaConfig {
        private String baseUrl;
        private String modelName;
        private double temperature;
        private double streamingTemperature;

        public String getBaseUrl() {
            return baseUrl;
        }

        public void setBaseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
        }

        public String getModelName() {
            return modelName;
        }

        public void setModelName(String modelName) {
            this.modelName = modelName;
        }

        public double getTemperature() {
            return temperature;
        }

        public void setTemperature(double temperature) {
            this.temperature = temperature;
        }

        public double getStreamingTemperature() {
            return streamingTemperature;
        }

        public void setStreamingTemperature(double streamingTemperature) {
            this.streamingTemperature = streamingTemperature;
        }
    }

    @ConfigurationProperties(prefix = "milvus")
    public static class MilvusConfig {
        private String host;
        private int port;
        private String collectionName;
        private String idFieldName;
        private String textFieldName;
        private String metadataFieldName;
        private String vectorFieldName;

        public String getHost() {
            return host;
        }

        public void setHost(String host) {
            this.host = host;
        }

        public int getPort() {
            return port;
        }

        public void setPort(int port) {
            this.port = port;
        }

        public String getCollectionName() {
            return collectionName;
        }

        public void setCollectionName(String collectionName) {
            this.collectionName = collectionName;
        }

        public String getIdFieldName() {
            return idFieldName;
        }

        public void setIdFieldName(String idFieldName) {
            this.idFieldName = idFieldName;
        }

        public String getTextFieldName() {
            return textFieldName;
        }

        public void setTextFieldName(String textFieldName) {
            this.textFieldName = textFieldName;
        }

        public String getMetadataFieldName() {
            return metadataFieldName;
        }

        public void setMetadataFieldName(String metadataFieldName) {
            this.metadataFieldName = metadataFieldName;
        }

        public String getVectorFieldName() {
            return vectorFieldName;
        }

        public void setVectorFieldName(String vectorFieldName) {
            this.vectorFieldName = vectorFieldName;
        }
    }
}