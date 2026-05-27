package com.ds.ai.dsx.domain;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * @author ds
 */
@Data
@Document(collection = "bot_memory")
public class BotMemory {

    /**
     * MongoDB 的文档唯一标识
     */
    @Id
    private String id;

    /**
     * 会话id
     */
    private String conversationId;

    /**
     * 用户id
     */
    private String userId;

    /**
     * 消息类型 system.系统消息 user.用户消息 assistant.AI返回消息
     */
    private String messageType;

    /**
     * 消息内容
     */
    private String content;

    /**
     * 创建时间
     */
    private String createTime;

}
