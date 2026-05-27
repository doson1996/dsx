package com.ds.ai.dsx.common.vo;

import lombok.Data;

/**
 * 客服机器人聊天返回参数
 *
 * @author ds
 */
@Data
public class ChatVo {

    private String message;

    private String sessionId;

    private String userId;

}
