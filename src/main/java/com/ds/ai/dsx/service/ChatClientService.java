package com.ds.ai.dsx.service;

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

}
