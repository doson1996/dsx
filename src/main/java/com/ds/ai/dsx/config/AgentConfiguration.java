package com.ds.ai.dsx.config;

import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import com.alibaba.cloud.ai.graph.checkpoint.savers.MemorySaver;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author ds
 * @date 2026/5/25
 * @description
 */
@Configuration
public class AgentConfiguration {

    @Bean
    public ReactAgent reactAgent(ChatModel chatModel) {
        return ReactAgent.builder()
                .name("dsx_chat_agent")
                // 对话记忆
                .saver(MemorySaver.builder().build())
                .model(chatModel)
//                .systemPrompt("你是一个有帮助的java编程AI助手")
                .build();
    }

}
