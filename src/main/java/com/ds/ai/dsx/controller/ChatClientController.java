package com.ds.ai.dsx.controller;

import com.ds.ai.dsx.common.result.Result;
import com.ds.ai.dsx.service.ChatClientService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author ds
 */
@RestController
@RequestMapping("chat-client")
public class ChatClientController {

    @Resource
    private ChatClientService chatClientService;

    @GetMapping("call")
    public Result<String> call(String question) {
        return Result.success(chatClientService.call(question));
    }

    @GetMapping("stream")
    public Flux<String> stream(String question) {
        return chatClientService.stream(question);
    }

    @GetMapping("offer")
    public Flux<String> offer(String username) {
        return chatClientService.offer(username);
    }

}
