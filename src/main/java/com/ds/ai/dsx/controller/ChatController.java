package com.ds.ai.dsx.controller;

import com.ds.ai.dsx.common.result.Result;
import com.ds.ai.dsx.service.ChatService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author ds
 * @date 2026/5/25
 * @description
 */
@RestController
@RequestMapping("chat")
public class ChatController {

    @Resource
    private ChatService chatService;

    @GetMapping("call")
    public Result<String> call(String question) {
        return Result.success(chatService.call(question));
    }

    @GetMapping("stream")
    public Flux<String> stream(String question) {
        return chatService.stream(question);
    }

    @GetMapping("memory")
    public Result<String> memory(String userId, String question) {
        return Result.success(chatService.memory(userId, question));
    }

}
