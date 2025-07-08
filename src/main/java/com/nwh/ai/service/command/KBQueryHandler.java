package com.nwh.ai.service.command;

import com.nwh.ai.service.chat.CustomAssistant;
import dev.langchain4j.data.document.Metadata;
import com.nwh.framework.util.response.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class KBQueryHandler implements CommandHandler {
    @Autowired
    CustomAssistant assistant;

    @Override
    public ResponseEntity execute(Metadata metadata, String voiceInput) {
        ResponseEntity responseEntity=new ResponseEntity();
        responseEntity.setType("KB_QUERY");
        responseEntity.setCode("1");
        responseEntity.setMessage(voiceInput);
        //responseEntity.setData(assistant.chat(metadata.getLong("memoryId"),voiceInput));
        responseEntity.setData(voiceInput);
        return responseEntity;
    }
}