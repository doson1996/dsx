package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.common.vo.ChatVo;
import com.ds.ai.dsx.service.SupportBotService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

/**
 * @author ds
 */
@Slf4j
@Service
public class SupportBotServiceImpl implements SupportBotService {

    @Resource
    private ChatClient chatClient;

    @Override
    public Flux<String> chat(String userId, String sessionId, String question) {
        return chatClient.prompt()
                .system("你是一个图数据库Neo4j官网页客服机器人，只能回答Neo4j图库相关问题，其他的问题按固定话术回复")
                .messages()
                .user(question)
                .stream()
                .content();
//                .map(content -> {
//                    ChatVo chatVo = new ChatVo();
//                    chatVo.setMessage(content);
//                    chatVo.setSessionId(sessionId);
//                    chatVo.setUserId(userId);
//                    return chatVo;
//                });
    }

}
