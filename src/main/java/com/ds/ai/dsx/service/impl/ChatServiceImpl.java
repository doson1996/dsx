package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.service.ChatService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

/**
 * @author ds
 * @date 2026/5/25
 * @description
 */
@Slf4j
@Service
public class ChatServiceImpl implements ChatService {

    @Resource
    private ChatModel chatModel;

    @Override
    public String call(String question) {
        return chatModel.call(question);
    }

    @Override
    public Flux<String> stream(String question) {
        return chatModel.stream(question);
    }
}
