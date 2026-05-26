package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.service.ChatClientService;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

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
        return chatClient.prompt()
                .system("你是一个JAVA编程AI助手，只能回答JAVA编程相关问题，其他的问题按固定话术回复")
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

    @SneakyThrows
    @Override
    public Flux<String> offer(String username) {
        ClassPathResource classPathResource = new ClassPathResource("/prompt/systemPrompt.txt");
        String systemTemp = new String(classPathResource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        PromptTemplate systemPromptTemplate = new PromptTemplate(systemTemp);
        String systemStr = systemPromptTemplate.render(Map.of("company", "远盛集团"));
        SystemMessage systemMessage = new SystemMessage(systemStr);

        classPathResource = new ClassPathResource("/prompt/userPrompt.st");
        String userTemp = new String(classPathResource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        PromptTemplate userPromptTemplate = new PromptTemplate(userTemp);
        String userStr = userPromptTemplate.render(Map.of("username", username));
        UserMessage userMessage = new UserMessage(userStr);
        Prompt prompt = new Prompt(List.of(systemMessage, userMessage));
        return chatClient.prompt(prompt)
                .stream()
                .content();
    }

}
