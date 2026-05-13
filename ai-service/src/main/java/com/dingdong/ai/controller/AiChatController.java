package com.dingdong.ai.controller;

import com.dingdong.ai.service.AssistantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AiChatController {

    // 注入刚才定义的 AI 助手
    private final AssistantService assistantService;

    /**
     * 提供给前端调用的对话接口
     * 访问路径: GET http://localhost:8080/ai/chat?message=你好
     */
    @GetMapping("/chat")
    public String chat(@RequestParam("message") String message) {
        System.out.println("收到用户问题: " + message);

        // 调用大模型获取回答
        String aiResponse = assistantService.chat(message);

        System.out.println("小黑回复: " + aiResponse);
        return aiResponse;
    }
}