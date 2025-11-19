package com.workerhub.app.config;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.chat.StreamingChatLanguageModel;
import dev.langchain4j.model.dashscope.QwenChatModel;
import dev.langchain4j.model.dashscope.QwenStreamingChatModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

/**
 * LangChain4j 配置
 * 使用通义千问（Qwen）
 */
@Slf4j
@Configuration
public class LangChainConfig {

    @Value("${ai.provider}")
    private String provider;

    // 通义千问配置
    @Value("${ai.qwen.api-key:}")
    private String qwenApiKey;

    @Value("${ai.qwen.model}")
    private String qwenModel;

    @Value("${ai.qwen.temperature}")
    private Float qwenTemperature;

    @Value("${ai.qwen.max-tokens}")
    private int qwenMaxTokens;

    @Value("${ai.qwen.timeout}")
    private Duration qwenTimeout;

    /**
     * 聊天模型（非流式）
     */
    @Bean
    public ChatLanguageModel chatLanguageModel() {
        log.info("Initializing ChatLanguageModel with provider: {}", provider);

        if ("qwen".equalsIgnoreCase(provider)) {
            if (qwenApiKey == null || qwenApiKey.isBlank()) {
                log.warn("Qwen API key is not configured!");
            }
            return QwenChatModel.builder()
                    .apiKey(qwenApiKey)
                    .modelName(qwenModel)
                    .temperature(qwenTemperature)
                    .maxTokens(qwenMaxTokens)
                    .build();
        } else {
            throw new IllegalArgumentException("Unsupported AI provider: " + provider);
        }
    }

    /**
     * 流式聊天模型
     */
    @Bean
    public StreamingChatLanguageModel streamingChatLanguageModel() {
        log.info("Initializing StreamingChatLanguageModel with provider: {}", provider);

        if ("qwen".equalsIgnoreCase(provider)) {
            if (qwenApiKey == null || qwenApiKey.isBlank()) {
                log.warn("Qwen API key is not configured!");
            }
            return QwenStreamingChatModel.builder()
                    .apiKey(qwenApiKey)
                    .modelName(qwenModel)
                    .temperature(qwenTemperature)
                    .maxTokens(qwenMaxTokens)
                    .build();
        } else {
            throw new IllegalArgumentException("Unsupported AI provider: " + provider);
        }
    }
}
