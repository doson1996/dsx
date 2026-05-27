package com.ds.ai.dsx.controller;

import com.ds.ai.dsx.common.vo.ChatVo;
import com.ds.ai.dsx.service.SupportBotService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author ds
 */
@RestController
@RequestMapping("bot")
public class SupportBotController {

    @Resource
    private SupportBotService supportBotService;

    @GetMapping("chat")
    public Flux<String> chat(@RequestParam(name = "userId") String userId,
                             @RequestParam(name = "sessionId", required = false) String sessionId,
                             @RequestParam(name = "question") String question) {
        return supportBotService.chat(userId, sessionId, question);
    }
}
