package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.service.ChatClientService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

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
        return chatClient.prompt("你是一个JAVA编程AI助手").user(question).call().content();
    }

}
