package com.ds.ai.dsx.service;

/**
 * @author ds
 * @date 2026/5/30
 * @description
 */
public interface MultimodalService {

    /**
     * 文本转图片
     *
     * @param text
     * @return
     */
    String text2Image(String text);

    /**
     * 文本转视频
     *
     * @param text
     * @return
     */
    String text2Video(String text);

}
