package com.ds.ai.dsx;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author ds
 * @date 2026/5/25
 * @description  -DAI_API_KEY=sk-
 *               LM Studio加载本地模型，将下载模型移到F:\LM Models\lmstudio-community，建立和模型名称一样的文件，把模型文件放入该文件
 *
 */
@Slf4j
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
