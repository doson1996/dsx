package com.ds.ai.dsx.service.impl;

import com.alibaba.cloud.ai.dashscope.image.DashScopeImageOptions;
import com.alibaba.cloud.ai.dashscope.video.DashScopeVideoOptions;
import com.alibaba.cloud.ai.dashscope.video.VideoModel;
import com.alibaba.cloud.ai.dashscope.video.VideoPrompt;
import com.alibaba.cloud.ai.dashscope.video.VideoResponse;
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

    @Resource
    private VideoModel videoModel;

    @Value("${spring.ai.dashscope.image.options.model:wanx-v1}")
    private String imageModelName;

    @Value("${spring.ai.dashscope.video.options.model:wan2.7-t2v-2026-04-25}")
    private String videoModelName;

    @Override
    public String text2Image(String text) {
        DashScopeImageOptions options = DashScopeImageOptions.builder()
                .model(imageModelName)
                .build();
        ImagePrompt imagePrompt = new ImagePrompt(text, options);
        ImageResponse imageResponse = imageModel.call(imagePrompt);
        // 返回图片地址
        return imageResponse.getResult().getOutput().getUrl();
    }

    @Override
    public String text2Video(String text) {
        DashScopeVideoOptions.ParametersOptions parametersOptions = DashScopeVideoOptions.ParametersOptions.builder()
                .resolution("1080P")
                .ratio("16:9")
                // 视频时长（秒）
                .duration(10)
                .promptExtend(true)
                .build();

        DashScopeVideoOptions.InputOptions inputOptions = new DashScopeVideoOptions.InputOptions();
        inputOptions.setPrompt(text);

        DashScopeVideoOptions options = DashScopeVideoOptions.builder()
                .model(videoModelName)
                .input(inputOptions)
                .parameters(parametersOptions)
                .build();

        VideoPrompt videoPrompt = VideoPrompt.builder()
                .options(options)
                .content(text)
                .build();
        VideoResponse videoResponse = videoModel.call(videoPrompt);
        // 返回视频地址
        return videoResponse.getResult().getOutput().videoUrl();
    }

}
