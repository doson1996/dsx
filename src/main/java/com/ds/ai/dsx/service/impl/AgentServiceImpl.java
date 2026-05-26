package com.ds.ai.dsx.service.impl;

import com.alibaba.cloud.ai.graph.NodeOutput;
import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import com.alibaba.cloud.ai.graph.exception.GraphRunnerException;
import com.ds.ai.dsx.service.AgentService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

/**
 * @author ds
 * @date 2026/5/25
 * @description
 */
@Service
public class AgentServiceImpl implements AgentService {

    @Resource
    private ReactAgent reactAgent;

    @Override
    public String call(String question) {
        try {
            return reactAgent.call(question).getText();
        } catch (GraphRunnerException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Flux<NodeOutput> stream(String question) {
        try {
            return reactAgent.stream(question);
        } catch (GraphRunnerException e) {
            throw new RuntimeException(e);
        }
    }
}
