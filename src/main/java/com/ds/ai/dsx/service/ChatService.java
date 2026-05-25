package com.ds.ai.dsx.service;

import reactor.core.publisher.Flux;

/**
 * @author ds
 * @date 2026/5/25
 * @description
 */
public interface ChatService {

    /**
     * 调用大模型问答
     *
     * @param question
     * @return
     */
    String call(String question);

    /**
     * 流式调用大模型问答
     *
     * @param question
     * @return
     */
    Flux<String> stream(String question);

}
