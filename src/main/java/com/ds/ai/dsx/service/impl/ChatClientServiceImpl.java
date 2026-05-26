package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.service.ChatClientService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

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

    @Override
    public Flux<String> offer(String username) {
        String systemTemp = """
                你是{company}的资深人力资源专员，精通入职offer的撰写规范
                请根据用户提供的信息，生成一份符合{company}企业规范的offer,要求如下：
                1.语言正式且温馨，符合{company}的官方文书风格
                2.包含核心要素：入职岗位、入职日期、薪资范围（税前）、核心福利、欢迎语
                3.以HTML格式输出
                4.结尾带上{company}的名称和人力资源部联系方式
                5.不要生成offer以外的东西
                """;

        PromptTemplate systemPromptTemplate = new PromptTemplate(systemTemp);
        String systemStr = systemPromptTemplate.render(Map.of("company", "远盛集团"));
        SystemMessage systemMessage = new SystemMessage(systemStr);

        String userTemp = """
                候选人信息如下：
                1.姓名：{username}
                2.入职岗位：Java开发工程师
                3.入职日期：2026.05.26
                4.薪资范围：按一线城市Java中级开发
                5.核心福利：参考大厂福利
                """;
        PromptTemplate userPromptTemplate = new PromptTemplate(userTemp);
        String userStr = userPromptTemplate.render(Map.of("username", username));
        UserMessage userMessage = new UserMessage(userStr);
        Prompt prompt = new Prompt(List.of(systemMessage, userMessage));
        return chatClient.prompt(prompt)
                .stream()
                .content();
    }

}
