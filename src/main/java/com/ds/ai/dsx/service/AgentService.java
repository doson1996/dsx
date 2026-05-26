package com.ds.ai.dsx.service;

import com.alibaba.cloud.ai.graph.NodeOutput;
import reactor.core.publisher.Flux;

/**
 * @author ds
 * @date 2026/5/25
 * @description
 */
public interface AgentService {

    /**
     * 调用Agent问答
     *
     * @param question
     * @return
     */
    String call(String question);

    /**
     * 流式调用Agent问答
     *
     * @param question
     * @return
     */
    Flux<NodeOutput> stream(String question);

}
