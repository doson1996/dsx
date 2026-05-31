package com.ds.ai.dsx.controller;

import com.ds.ai.dsx.service.VectorService;
import jakarta.annotation.Resource;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author ds
 * @date 2026/6/1
 * @description 向量化
 */
@RestController
@RequestMapping("vector")
public class VectorController {

    @Resource
    private VectorService vectorService;

    @GetMapping("embedding")
    public EmbeddingResponse embedding(String text) {
        return vectorService.embedding(text);
    }

}
