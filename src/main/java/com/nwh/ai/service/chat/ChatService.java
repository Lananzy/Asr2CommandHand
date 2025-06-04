package com.nwh.ai.service.chat;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.service.AiServices;
import org.springframework.stereotype.Component;

import static com.nwh.ai.util.ChatRequestUtil.parseAIResponse;

@Component
public class ChatService {


    private static final ChatLanguageModel chatModel = OllamaChatModel.builder()
            .baseUrl("http://10.71.6.15:11434")
            .modelName("deepseek-r1:32b")
            .temperature(0.5)
            .build();



}