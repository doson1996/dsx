package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.service.ChatClientService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

/**
 * @author ds
 */
@Slf4j
@Service
public class ChatClientServiceImpl implements ChatClientService {

    @Resource
    private ChatClient chatClient;

    @Override
    public String call(String question) {
        return chatClient.prompt("你是一个JAVA编程AI助手")
                .user(question)
                .call()
                .content();
    }

    @Override
    public Flux<String> stream(String question) {
        return chatClient.prompt()
                .system("你是一个JAVA编程AI助手，只能回答JAVA编程相关问题，其他的问题按固定话术回复")
                .user(question)
                .stream()
                .content();
    }

}
