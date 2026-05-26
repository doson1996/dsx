package com.ds.ai.dsx.service;

import reactor.core.publisher.Flux;

/**
 * @author ds
 */
public interface ChatClientService {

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

    /**
     * 大模型生成offer
     *
     * @param username
     * @return
     */
    Flux<String> offer(String username);

}
