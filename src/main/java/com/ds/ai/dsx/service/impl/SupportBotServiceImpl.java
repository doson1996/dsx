package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.llm.memory.BotChatMemory;
import com.ds.ai.dsx.service.SupportBotService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * @author ds
 */
@Slf4j
@Service
public class SupportBotServiceImpl implements SupportBotService {

    @Resource
    private ChatClient chatClient;

    @Resource
    private BotChatMemory botChatMemory;

    @Override
    public Flux<String> chat(String userId, String conversationId, String question) {
        UserMessage userMessage = new UserMessage(question);
//        SystemMessage systemMessage = new SystemMessage("你是一个图数据库Neo4j官网页客服机器人，只能回答Neo4j图库相关问题，其他的问题按固定话术回复");
        SystemMessage systemMessage = new SystemMessage("你是一个机器人，能回答用户任何问题");

        // 获取历史会话记录
        List<Message> messages = botChatMemory.get(conversationId);
        messages.add(systemMessage);

        Flux<String> contentFlux = chatClient.prompt()
                .messages(messages)
                .stream()
                .content();

        // 使用 sink 收集完整内容用于日志和存储
        return Flux.create(sink -> {
            StringBuilder fullContent = new StringBuilder();
            contentFlux.subscribe(
                    content -> {
                        fullContent.append(content);
                        sink.next(content);
                    },
                    sink::error,
                    () -> {
                        String completeContent = fullContent.toString();
                        log.info("用户ID: {}, 会话ID: {}, 完整回复: {}", userId, conversationId, completeContent);
                        // 保存完整的会话记录
                        botChatMemory.add(conversationId, List.of(userMessage, new AssistantMessage(completeContent)));
                        sink.complete();
                    }
            );
        });
    }

}
