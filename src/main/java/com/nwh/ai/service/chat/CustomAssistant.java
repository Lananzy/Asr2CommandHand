package com.nwh.ai.service.chat;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface CustomAssistant {
    //@SystemMessage("首先根据已知信息，简洁和专业的来回答问题，如果无法从中得到答案，其次再尝试根据常识和训练集来推导出答案，如果无法根据已知信息、常识、训练集中得到答案，请说\n" +
    //        "“根据已知信息、现有常识无法回答该问题”，不允许在答案中添加编造成分，答案请使用中文")
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);
}