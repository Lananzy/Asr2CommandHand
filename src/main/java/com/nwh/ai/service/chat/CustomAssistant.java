package com.nwh.ai.service.chat;

import dev.langchain4j.service.*;
import dev.langchain4j.service.spring.AiService;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

//@AiService
@AiService(wiringMode = EXPLICIT,
        streamingChatModel = "streamingChatLanguageModel",
        chatMemoryProvider = "chatMemoryProvider",
        retrievalAugmentor = "retrievalAugmentor")
public interface CustomAssistant {
    @SystemMessage("首先根据已知信息，简洁和专业的来回答问题，如果无法从中得到答案，其次再尝试根据常识和训练集来推导出答案，如果无法根据已知信息、常识、训练集中得到答案，请说“根据已知信息、现有常识无法回答该问题”，不允许在答案中添加编造成分，使用中文进行回答")
    @UserMessage("用户问题：{{prompt}}")
    TokenStream chat(@MemoryId Long memoryId, @V("prompt") String userMessage);
}