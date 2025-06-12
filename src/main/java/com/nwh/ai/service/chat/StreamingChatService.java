package com.nwh.ai.service.chat;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.model.chat.StreamingChatLanguageModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.chat.response.StreamingChatResponseHandler;
import dev.langchain4j.model.ollama.OllamaStreamingChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.function.Consumer;

@Service
public class StreamingChatService {
    @Autowired
    StreamingChatLanguageModel streamingChatLanguageModel;
    @Autowired
    ChatMemoryProvider chatMemoryProvider;
    public void chat(String memoryId, String userMessage, Consumer<String> partialResponseConsumer) {
        // 获取与用户关联的会话记忆
        ChatMemory chatMemory = chatMemoryProvider.get(memoryId);

        // 将用户消息添加到记忆
        chatMemory.add(UserMessage.from(userMessage));

        // 调用模型并处理流式响应
        streamingChatLanguageModel.chat(chatMemory.messages(), new StreamingChatResponseHandler() {
            @Override
            public void onPartialResponse(String partialResponse) {
                partialResponseConsumer.accept(partialResponse);
            }
            @Override
            public void onCompleteResponse(ChatResponse chatResponse) {
                // 将完整回复添加到记忆
                AiMessage aiMessage = chatResponse.aiMessage();
                chatMemory.add(aiMessage);
            }
            @Override
            public void onError(Throwable error) {
                error.printStackTrace();
            }
        });
    }
}