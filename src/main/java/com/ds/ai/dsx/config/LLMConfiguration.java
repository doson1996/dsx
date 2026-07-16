package com.ds.ai.dsx.config;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.model.chat.ChatModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author ds
 */
@Slf4j
@Configuration
public class LLMConfiguration {

    /**
     * 千问大模型
     *
     * @return
     */
    @Bean
    public ChatModel qwenChatModel() {
        return QwenChatModel.builder()
                .apiKey(System.getProperty("AI_API_KEY"))
                .modelName("qwen-plus-1220")
                .build();
    }


}
