package com.workerhub.app.service;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.model.StreamingResponseHandler;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.chat.StreamingChatLanguageModel;
import dev.langchain4j.model.output.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.function.Consumer;

/**
 * AI 生成服务
 * 负责调用 LLM 生成内容
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AIGeneratorService {

    private final ChatLanguageModel chatModel;
    private final StreamingChatLanguageModel streamingChatModel;
    private final PromptTemplateService promptTemplateService;
    private final CacheManager cacheManager;

    /**
     * 同步生成（非流式）
     */
    public String generate(String appType, String input, String mode) {
        // 构建 prompt
        String prompt = promptTemplateService.buildPrompt(appType, input, mode);
        log.debug("Generated prompt: {}", prompt);

        // 尝试从缓存获取
        String cacheKey = generateCacheKey(appType, input, mode);
        Cache cache = cacheManager.getCache("aiCache");
        if (cache != null) {
            String cached = cache.get(cacheKey, String.class);
            if (cached != null) {
                log.info("Cache hit for key: {}", cacheKey);
                return cached;
            }
        }

        // 调用 LLM
        String result = chatModel.generate(prompt);
        log.debug("AI response: {}", result);

        // 缓存结果
        if (cache != null) {
            cache.put(cacheKey, result);
        }

        return result;
    }

    /**
     * 流式生成
     */
    public void generateStream(String appType, String input, String mode,
                                Consumer<String> onNext,
                                Runnable onComplete,
                                Consumer<Throwable> onError) {
        // 构建 prompt
        String prompt = promptTemplateService.buildPrompt(appType, input, mode);
        log.debug("Generated prompt for streaming: {}", prompt);

        // 检查缓存
        String cacheKey = generateCacheKey(appType, input, mode);
        Cache cache = cacheManager.getCache("aiCache");
        if (cache != null) {
            String cached = cache.get(cacheKey, String.class);
            if (cached != null) {
                log.info("Cache hit for streaming key: {}", cacheKey);
                // 模拟流式输出缓存的内容
                simulateStreaming(cached, onNext, onComplete);
                return;
            }
        }

        // 流式调用 LLM
        StringBuilder fullResponse = new StringBuilder();

        streamingChatModel.generate(prompt, new StreamingResponseHandler<>() {
            @Override
            public void onNext(String token) {
                fullResponse.append(token);
                onNext.accept(token);
            }

            @Override
            public void onComplete(Response<AiMessage> response) {
                log.debug("Streaming completed, full response: {}", fullResponse);
                // 缓存完整响应
                if (cache != null) {
                    cache.put(cacheKey, fullResponse.toString());
                }
                onComplete.run();
            }

            @Override
            public void onError(Throwable error) {
                log.error("Streaming error occurred", error);
                onError.accept(error);
            }
        });
    }

    /**
     * 模拟流式输出（用于缓存命中场景）
     */
    private void simulateStreaming(String content, Consumer<String> onNext, Runnable onComplete) {
        new Thread(() -> {
            try {
                // 按字符逐个发送，模拟打字机效果
                for (char c : content.toCharArray()) {
                    onNext.accept(String.valueOf(c));
                    Thread.sleep(20); // 20ms 延迟
                }
                onComplete.run();
            } catch (InterruptedException e) {
                log.error("Simulated streaming interrupted", e);
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    /**
     * 生成缓存 key
     */
    private String generateCacheKey(String appType, String input, String mode) {
        String raw = appType + ":" + input + ":" + (mode != null ? mode : "");
        return "ai:cache:" + md5(raw);
    }

    /**
     * MD5 哈希
     */
    private String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(input.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }
}
