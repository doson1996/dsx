package com.ds.ai.dsx.config;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.community.model.dashscope.QwenStreamingChatModel;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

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

    @Bean
    public StreamingChatModel streamingChatModel() {
        return QwenStreamingChatModel.builder()
                .apiKey(System.getProperty("AI_API_KEY"))
                .modelName("qwen-plus-1220")
                .build();
    }

    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        Map<String, ChatMemory> chatMemoryMap = new ConcurrentHashMap<>();
        return userId ->
                chatMemoryMap.computeIfAbsent((String) userId, k -> MessageWindowChatMemory.builder()
                .maxMessages(10)
                .build());
    }

}
