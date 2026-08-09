package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.service.ChatService;
import dev.langchain4j.chain.ConversationalChain;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.chat.response.StreamingChatResponseHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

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

    @Autowired
    private StreamingChatModel streamingChatModel;

    @Autowired
    private ChatMemoryProvider chatMemoryProvider;

    @Override
    public String call(String question) {
        return chatModel.chat(question);
    }

    @Override
    public Flux<String> stream(String question) {
        return Flux.create(fluxSink -> streamingChatModel.chat(question, new StreamingChatResponseHandler() {

            @Override
            public void onPartialResponse(String partialResponse) {
                fluxSink.next(partialResponse);
            }

            @Override
            public void onCompleteResponse(ChatResponse chatResponse) {
                fluxSink.complete();
            }

            @Override
            public void onError(Throwable throwable) {
                fluxSink.error(throwable);
            }
        }));
    }

    @Override
    public String memory(String userId, String question) {
        ChatMemory chatMemory = chatMemoryProvider.get(userId);
        ConversationalChain conversationalChain = ConversationalChain.builder()
                .chatModel(chatModel)
                .chatMemory(chatMemory)
                .build();

        return conversationalChain.execute(question);
    }

}
