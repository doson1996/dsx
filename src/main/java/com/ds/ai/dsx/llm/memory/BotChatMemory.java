package com.ds.ai.dsx.llm.memory;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.ds.ai.dsx.domain.BotMemory;
import com.ds.ai.dsx.repo.BotMemoryRepository;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.*;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 基于mongo实现客服机器人记忆
 *
 * @author ds
 */
public class BotChatMemory implements ChatMemory {

    @Resource
    private BotMemoryRepository botMemoryRepository;

    @Override
    public void add(String conversationId, List<Message> messages) {
        if (StrUtil.isBlank(conversationId) || CollectionUtils.isEmpty(messages))
            return;
        List<BotMemory> list = messages.stream()
                .filter(Objects::nonNull)
                .map(message -> {
                    BotMemory botMemory = new BotMemory();
                    botMemory.setConversationId(conversationId);
                    botMemory.setMessageType(message.getMessageType().getValue());
                    botMemory.setContent(message.getText());
                    botMemory.setCreateTime(DateUtil.now());
                    return botMemory;
                }).collect(Collectors.toList());
        botMemoryRepository.saveAll(list);
    }

    @Override
    public List<Message> get(String conversationId) {
        if (StrUtil.isBlank(conversationId))
            return new ArrayList<>();

        List<BotMemory> botMemories = botMemoryRepository.findByConversationId(conversationId);
        if (CollectionUtils.isEmpty(botMemories))
            return new ArrayList<>();

        return botMemories.stream()
                .filter(Objects::nonNull)
                .map(botMemory -> {
                    Message message = null;
                    String messageTypeStr = botMemory.getMessageType();
                    if (StrUtil.isNotBlank(messageTypeStr)) {
                        MessageType messageType = MessageType.fromValue(messageTypeStr);
                        message = switch (messageType) {
                            case SYSTEM -> new SystemMessage(botMemory.getContent());
                            case USER -> new UserMessage(botMemory.getContent());
                            case ASSISTANT -> new AssistantMessage(botMemory.getContent());
                            default -> null;
                        };
                    }
                    return message;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @Override
    public void clear(String conversationId) {
        if (StrUtil.isBlank(conversationId))
            return;
        // 清理客服机器人记忆
        botMemoryRepository.deleteByConversationId(conversationId);
    }

}
