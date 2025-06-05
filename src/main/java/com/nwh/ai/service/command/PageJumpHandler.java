package com.nwh.ai.service.command;

import dev.langchain4j.data.document.Metadata;
import com.nwh.framework.util.response.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class PageJumpHandler implements CommandHandler {
    @Override
    public ResponseEntity execute(Metadata metadata, String voiceInput) {
        ResponseEntity responseEntity=new ResponseEntity();
        responseEntity.setType("PAGE_JUMP");
        String route = metadata.getString("target");
        responseEntity.setCode(route.isEmpty()?"0":"1");
        responseEntity.setMessage(metadata.getString("text"));
        responseEntity.setData(route.isEmpty()?"未找到跳转路由":route);
        return responseEntity;
    }
}