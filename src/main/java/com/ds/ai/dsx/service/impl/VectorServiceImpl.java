package com.ds.ai.dsx.service.impl;

import com.ds.ai.dsx.service.VectorService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

/**
 * @author ds
 */
@Slf4j
@Service
public class VectorServiceImpl implements VectorService {

    @Resource
    private EmbeddingModel embeddingModel;

}
