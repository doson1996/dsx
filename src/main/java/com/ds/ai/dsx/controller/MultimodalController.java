package com.ds.ai.dsx.controller;

import com.ds.ai.dsx.service.impl.MultimodalServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author ds
 * @date 2026/5/30
 * @description 多模态模型控制器
 */
@RestController
@RequestMapping("multimodal")
public class MultimodalController {

    @Resource
    private MultimodalServiceImpl multimodalService;

    @GetMapping("text2image")
    public String text2image(String text) {
        return multimodalService.text2Image(text);
    }

    @GetMapping("text2Video")
    public String text2Video(String text) {
        return multimodalService.text2Video(text);
    }

}
