package com.nwh.ai.controller;


//import com.nwh.ai.config.UserChatMemoryProvider;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import com.nwh.ai.service.chat.CustomAssistant;
//import com.nwh.ai.service.chat.StreamingChatService;
import com.nwh.ai.service.chat.StreamingChatService;
import com.nwh.ai.service.voice.VoiceControlProcessor;
import com.nwh.framework.base.BaseController;
import com.nwh.framework.util.response.ResponseCode;
import com.nwh.framework.util.response.ResponseEntity;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.TokenStream;
import io.swagger.v3.oas.annotations.Operation;
import org.apache.commons.lang3.StringUtils;
import org.apache.tika.parser.microsoft.onenote.fsshttpb.util.UuidUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;

@RestController
@RequestMapping("/Ai")
public class VoiceRecognitionController extends BaseController {
    @Autowired
    VoiceControlProcessor voiceControlProcessor;
    @Autowired
    CustomAssistant assistant;
    @Autowired
    StreamingChatService chatService;

    @Operation(summary = "导入音频文件语音识别")
    @PostMapping("/importVoice")
    public ResponseEntity<Object> importVoiceCommand(@RequestParam("file") MultipartFile file,@RequestParam("memoryId") Long memoryId) {
        ResponseEntity<Object> response = new ResponseEntity<>();
        try {
            // 1. 语音转文字
            String text = voiceToText(file);
            if (StringUtils.isBlank(text)) {
                response.setCode(ResponseCode.FAIL);
                response.setMessage("语音识别失败");
                return response;
            }
            return voiceControlProcessor.processVoiceCommand(text,memoryId);
        } catch (Exception e) {
            response.setCode(ResponseCode.FAIL);
            response.setMessage("处理失败: " + e.getMessage());
            e.printStackTrace();
        }
        return response;
    }
    @Operation(summary = "根据文本识别动作")
    @PostMapping("/textCommand")
    public ResponseEntity<Object> processTextCommand(@RequestParam("text") String text,@RequestParam("memoryId") Long memoryId) {
        ResponseEntity<Object> response = new ResponseEntity<>();
        try {
            return voiceControlProcessor.processVoiceCommand(text,memoryId);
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

    @Operation(summary = "普通聊天")
    @PostMapping("/chat")
    public SseEmitter chat(@RequestParam("message") String message,@RequestParam("memoryId") Long memoryId) {
        // 创建SseEmitter，设置超时时间（单位：毫秒）
        SseEmitter emitter = new SseEmitter(30_000L);

        // 使用AtomicBoolean跟踪SseEmitter状态
        AtomicBoolean isEmitterCompleted = new AtomicBoolean(false);

        // 获取TokenStream并配置回调
        TokenStream tokenStream = assistant.chat(memoryId, message);

        tokenStream
                .onPartialResponse(partialResponse -> {
                    try {
                        // 只有当emitter未完成时才发送数据
                        if (!isEmitterCompleted.get()) {
                            emitter.send(SseEmitter.event().data(partialResponse));
                        }
                    } catch (IOException e) {
                        if (!isEmitterCompleted.getAndSet(true)) {
                            emitter.completeWithError(e);
                        }
                    }
                })
                .onCompleteResponse(chatResponse -> {
                    if (!isEmitterCompleted.getAndSet(true)) {
                        emitter.complete();
                    }
                })
                .onError(error -> {
                    error.printStackTrace();
                    if (!isEmitterCompleted.getAndSet(true)) {
                        emitter.completeWithError(error);
                    }
                })
                .start(); // 启动TokenStream处理

        // 配置SseEmitter生命周期回调
        emitter.onCompletion(() -> {
            System.out.println("Emitter completed");
            isEmitterCompleted.set(true);
        });

        emitter.onTimeout(() -> {
            System.out.println("Emitter timed out");
            if (!isEmitterCompleted.getAndSet(true)) {
                emitter.complete();
            }
        });

        emitter.onError(error -> {
            error.printStackTrace();
            if (!isEmitterCompleted.getAndSet(true)) {
                emitter.completeWithError(error);
            }
        });

        return emitter;
    }

    @Operation(summary = "流式聊天")
    @PostMapping("/streamChat")
    public SseEmitter streamChat(@RequestBody Map<String,  String> message) {
        SseEmitter emitter = new SseEmitter(30_000L);
        chatService.chat(message.get("memoryId"), message.get("message"), partialResponse -> {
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