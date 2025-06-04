package com.nwh.ai.service.command;

import com.nwh.ai.util.ChatRequestUtil;
import dev.langchain4j.data.document.Metadata;
import com.nwh.framework.util.response.ResponseEntity;
public class KBQueryHandler implements CommandHandler {
    @Override
    public ResponseEntity execute(Metadata metadata, String voiceInput) {
        ResponseEntity responseEntity=new ResponseEntity();
        responseEntity.setType("KB_QUERY");
        responseEntity.setCode("1");
        responseEntity.setMessage(voiceInput);
        responseEntity.setData(ChatRequestUtil.parseAIResponse(ChatRequestUtil.sendChatRequest(voiceInput, "", "deepseek-r1:32b")));
        return responseEntity;
    }
}