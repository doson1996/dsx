package com.ds.ai.dsx.controller;

import com.alibaba.cloud.ai.graph.NodeOutput;
import com.ds.ai.dsx.common.result.Result;
import com.ds.ai.dsx.service.AgentService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

/**
 * @author ds
 * @date 2026/5/25
 * @description
 */
@RestController
@RequestMapping("agent")
public class DsxAgentController {

    @Resource
    private AgentService agentService;

    @GetMapping("call")
    public Result<String> call(String question) {
        return Result.success(agentService.call(question));
    }

    @GetMapping("stream")
    public Flux<NodeOutput> stream(String question) {
        return agentService.stream(question);
    }

}
