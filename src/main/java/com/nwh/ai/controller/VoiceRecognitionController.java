package com.nwh.ai.controller;


//import com.nwh.ai.config.UserChatMemoryProvider;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import com.nwh.ai.service.chat.CustomAssistant;
//import com.nwh.ai.service.chat.StreamingChatService;
import com.nwh.ai.service.chat.StreamingChatService;
import com.nwh.ai.service.voice.VoiceControlProcessor;
import com.nwh.framework.util.response.ResponseCode;
import com.nwh.framework.util.response.ResponseEntity;
import dev.langchain4j.model.chat.request.ChatRequest;
import org.apache.commons.lang3.StringUtils;
import org.apache.tika.parser.microsoft.onenote.fsshttpb.util.UuidUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/Ai")
public class VoiceRecognitionController {
    @Autowired
    VoiceControlProcessor voiceControlProcessor;
    @Autowired
    CustomAssistant assistant;
    @Autowired
    StreamingChatService chatService;

    @PostMapping("/importVoice")
    public ResponseEntity<Object> importVoiceCommand(@RequestParam("file") MultipartFile file) {
        ResponseEntity<Object> response = new ResponseEntity<>();
        try {
            // 1. 语音转文字
            String text = voiceToText(file);
            if (StringUtils.isBlank(text)) {
                response.setCode(ResponseCode.FAIL);
                response.setMessage("语音识别失败");
                return response;
            }
            return voiceControlProcessor.processVoiceCommand(text);
        } catch (Exception e) {
            response.setCode(ResponseCode.FAIL);
            response.setMessage("处理失败: " + e.getMessage());
            e.printStackTrace();
        }
        return response;
    }

    @PostMapping("/textCommand")
    public ResponseEntity<Object> processTextCommand(@RequestParam("text") String text) {
        ResponseEntity<Object> response = new ResponseEntity<>();
        try {
            return voiceControlProcessor.processVoiceCommand(text);
        } catch (Exception e) {
            response.setCode(ResponseCode.FAIL);
            response.setMessage("处理失败: " + e.getMessage());
            e.printStackTrace();
        }
        return response;
    }

    private String voiceToText(MultipartFile file) throws Exception {

        HttpResponse response = HttpRequest.post("http://10.71.6.15:8000/api/recognize")
                .form("file", file.getInputStream(), file.getOriginalFilename())
                .execute();
        if (response.getStatus() == 200) {
            JSONObject result = new JSONObject(response.body());
            return result.getStr("text");
        } else {
            throw new Exception("语音识别服务返回错误: " + response.getStatus());
        }
    }

    @PostMapping("/chat")
    public Object chat(@RequestParam("message") String message) throws Exception {
        return assistant.chat(1, message);
    }

    @PostMapping("/streamChat")
    public SseEmitter streamChat(@RequestBody String message) {
        SseEmitter emitter = new SseEmitter(30_000L);

        // 从请求中获取或生成会话ID（如用户ID、会话Token等）
        String memoryId = "1";

        chatService.chat(memoryId, message, partialResponse -> {
            try {
                emitter.send(SseEmitter.event().data(partialResponse));
            } catch (IOException e) {
                emitter.completeWithError(e);
            }
        });

        emitter.onCompletion(() -> System.out.println("Emitter completed"));
        emitter.onTimeout(() -> emitter.complete());
        emitter.onError(emitter::completeWithError);
        return emitter;
    }
}