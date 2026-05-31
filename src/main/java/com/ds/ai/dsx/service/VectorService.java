package com.ds.ai.dsx.service;

import org.springframework.ai.embedding.EmbeddingResponse;

/**
 * @author ds
 */
public interface VectorService {

    /**
     * 向量化
     *
     * @param text
     * @return
     */
    EmbeddingResponse embedding(String text);

}
