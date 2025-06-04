package com.nwh.ai.util;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.StringUtils;

public class ChatRequestUtil {
    /**
     * 封装的聊天请求方法
     * @param query 问题查询语句
     * @param kbName 知识库名称 传参默认samples
     * @param model 模型名称 请传参  deepseek-r1:32b,调不通就换7b
     * @return 响应内容，如果请求失败返回 null
     */
    public static String sendChatRequest(String query, String kbName, String model) {
        // 构建请求的 JSON 数据
        JSONObject requestJson = new JSONObject();
        requestJson.put("query", query);
        requestJson.put("mode", "local_kb");
        requestJson.put("kb_name", StringUtils.isNotBlank(kbName)? kbName : "samples");
        requestJson.put("top_k", 3);
        requestJson.put("score_threshold", 2);
        requestJson.put("stream", false);
        requestJson.put("model", StringUtils.isNotBlank(model)? model : "deepseek-r1:32b");
        requestJson.put("temperature", 0.7);
        requestJson.put("max_tokens", 0);
        requestJson.put("prompt_name", "default");
        requestJson.put("return_direct", false);

        // 发送 POST 请求
        HttpResponse response = HttpRequest.post("http://10.71.6.15:7861/chat/kb_chat")
                .header("accept", "application/json")
                .header("Content-Type", "application/json; charset=UTF-8")
                .body(requestJson.toString())
                .execute();

        // 获取响应状态码
        int statusCode = response.getStatus();
        if (statusCode == 200) {
            // 请求成功，获取响应内容
            return response.body();
        } else {
            // 请求失败，打印错误信息
            System.err.println("请求失败，响应码: " + statusCode);
            System.err.println("错误信息: " + response.body());
            return null;
        }
    }

    public static String parseAIResponse(String jsonStr) {
        // 去除多余的转义字符
        jsonStr = jsonStr.replace("\\\"", "\"").replace("\\\\", "\\");
        // 去除首尾多余的引号
        if (jsonStr.startsWith("\"") && jsonStr.endsWith("\"")) {
            jsonStr = jsonStr.substring(1, jsonStr.length() - 1);
        }

        try {
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode rootNode = objectMapper.readTree(jsonStr);
            JsonNode choices = rootNode.path("choices");
            if (choices.isArray() && choices.size() > 0) {
                JsonNode message = choices.get(0).path("message");
                String content = message.path("content").asText();
                int startIndex = content.indexOf("</think>");
                if (startIndex != -1) {
                    content = content.substring(startIndex + "</think>".length()).trim();
                }
                return content;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }
    public static void main(String[] args) {
        String responseStr = sendChatRequest("质量验评完成率低于进度完成率，该怎么办？","","");
        String result = parseAIResponse(responseStr);
        System.out.println(result);
    }
}