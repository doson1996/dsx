package com.ds.ai.dsx.service.impl;

import com.alibaba.cloud.ai.dashscope.image.DashScopeImageOptions;
import com.ds.ai.dsx.service.MultimodalService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * @author ds
 * @date 2026/5/30
 * @description
 */
@Slf4j
@Service
public class MultimodalServiceImpl implements MultimodalService {

    @Resource
    private ImageModel imageModel;

    @Value("${spring.ai.dashscope.image.options.model:wanx-v1}")
    private String modelName;

    @Override
    public String text2Image(String text) {
        DashScopeImageOptions options = DashScopeImageOptions.builder()
                .model(modelName)
                .build();
        ImagePrompt imagePrompt = new ImagePrompt(text, options);
        ImageResponse imageResponse = imageModel.call(imagePrompt);
        // 返回图片地址
        return imageResponse.getResult().getOutput().getUrl();
    }
}
