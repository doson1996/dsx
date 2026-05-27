package com.ds.ai.dsx.service;

import com.ds.ai.dsx.common.vo.ChatVo;
import reactor.core.publisher.Flux;

/**
 * @author ds
 */
public interface SupportBotService {

    /**
     * 客服机器人聊天
     *
     * @param userId    用户id
     * @param sessionId 会话id
     * @param question  问题
     * @return
     */
    Flux<String> chat(String userId, String sessionId, String question);

}
