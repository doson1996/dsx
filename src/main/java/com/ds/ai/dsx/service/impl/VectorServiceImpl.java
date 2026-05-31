package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.service.VectorService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingOptions;
import org.springframework.ai.embedding.EmbeddingRequest;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author ds
 */
@Slf4j
@Service
public class VectorServiceImpl implements VectorService {

    @Resource
    private EmbeddingModel embeddingModel;

    @Value("${spring.ai.dashscope.embedding.options.model:text-embedding-v1}")
    private String modelName;

    @Override
    public EmbeddingResponse embedding(String text) {
        EmbeddingOptions options = EmbeddingOptions.builder()
                .model(modelName)
                .build();

        EmbeddingRequest embeddingRequest = new EmbeddingRequest(List.of(text), options);
        return embeddingModel.call(embeddingRequest);
    }

}
