package com.ds.ai.dsx.controller;

import com.ds.ai.dsx.common.Result;
import com.ds.ai.dsx.service.ChatClientService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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

}
