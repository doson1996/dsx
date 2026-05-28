package com.ds.ai.dsx.config;

import java.net.http.HttpClient;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

/**
 * @author ds
 * @date 2026/5/27
 * @description 兼容使用LM Studio本地模型
 */
@Slf4j
@Configuration
public class RestConfiguration {

    @Bean
    @ConditionalOnProperty(name = "spring.ai.model.chat", havingValue = "openai")
    public RestClient.Builder restClientBuilder() {
        HttpClient httpClient = HttpClient.newBuilder()
                // 核心：强制使用 HTTP/1.1
                .version(HttpClient.Version.HTTP_1_1)
                .build();
        log.info("连接LM Studio本地模型，使用 HTTP/1.1");
        return RestClient.builder()
                .requestFactory(new JdkClientHttpRequestFactory(httpClient));
    }

}
