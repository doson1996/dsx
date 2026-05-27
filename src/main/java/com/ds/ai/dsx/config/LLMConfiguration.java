package com.ds.ai.dsx.config;

import com.ds.ai.dsx.llm.memory.BotChatMemory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author ds
 */
@Slf4j
@Configuration
public class LLMConfiguration {

    @Bean
    public ChatClient chatClient(ChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }

    @Bean
    public BotChatMemory botChatMemory() {
        return new BotChatMemory();
    }

}
