package com.nwh.ai.config;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
class UserChatMemoryStore implements ChatMemoryStore {


    private static final String KEY_PREFIX = "chat_messages:";
    @Autowired
    private final RedisTemplate<String, String> redisTemplate;

    @Autowired
    public UserChatMemoryStore(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public List<ChatMessage> getMessages(Object memoryId) {
        String key = keyFor(memoryId);
        String json = redisTemplate.opsForValue().get(key);
        return json != null ? ChatMessageDeserializer.messagesFromJson(json) : new ArrayList<ChatMessage>();
    }

    @Override
    public void updateMessages(Object memoryId, List<ChatMessage> messages) {
        String key = keyFor(memoryId);
        String json = ChatMessageSerializer.messagesToJson(messages);
        redisTemplate.opsForValue().set(key, json);
    }

    @Override
    public void deleteMessages(Object memoryId) {
        String key = keyFor(memoryId);
        redisTemplate.delete(key);
    }

    private String keyFor(Object memoryId) {
        return KEY_PREFIX + memoryId;
    }

}
