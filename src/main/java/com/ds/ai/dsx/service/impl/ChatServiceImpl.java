package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.service.ChatService;
import dev.langchain4j.model.chat.ChatModel;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author ds
 * @date 2026/5/25
 * @description
 */
@Slf4j
@Service
public class ChatServiceImpl implements ChatService {

    @Autowired
    private ChatModel chatModel;

    @Override
    public String call(String question) {
        return chatModel.chat(question);
    }

}
