package com.workerhub.app.controller;

import com.workerhub.app.aspect.RateLimit;
import com.workerhub.app.dto.ApiResponse;
import com.workerhub.app.dto.GenerateRequest;
import com.workerhub.app.service.AIGeneratorService;
import com.workerhub.app.service.PromptTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * AI 生成控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Tag(name = "AI Generator", description = "AI 生成相关接口")
public class AIController {

    private final AIGeneratorService aiService;
    private final PromptTemplateService promptTemplateService;

    // 异步执行器（用于 SSE）
    private final ExecutorService executor = Executors.newCachedThreadPool();

    /**
     * 获取所有支持的应用类型
     */
    @GetMapping("/apps")
    @Operation(summary = "获取所有应用类型")
    public ApiResponse<Map<String, String>> getApps() {
        return ApiResponse.success(promptTemplateService.getAllAppTypes());
    }

    /**
     * 同步生成（非流式）
     */
    @PostMapping("/generate")
    @RateLimit
    @Operation(summary = "同步生成内容")
    public ApiResponse<String> generate(@Valid @RequestBody GenerateRequest request) {
        log.info("Received generate request: appType={}, input={}, mode={}",
                request.getAppType(), request.getInput(), request.getMode());

        String result = aiService.generate(
                request.getAppType(),
                request.getInput(),
                request.getMode()
        );

        return ApiResponse.success(result);
    }

    /**
     * 流式生成（SSE）
     */
    @GetMapping(value = "/generate/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    @RateLimit
    @Operation(summary = "流式生成内容（SSE）")
    public SseEmitter streamGenerate(
            @RequestParam String appType,
            @RequestParam String input,
            @RequestParam(required = false) String mode) {

        log.info("Received stream generate request: appType={}, input={}, mode={}",
                appType, input, mode);

        // 创建 SSE 发射器（60 秒超时）
        SseEmitter emitter = new SseEmitter(60000L);

        // 异步处理
        executor.execute(() -> {
            try {
                aiService.generateStream(
                        appType,
                        input,
                        mode,
                        // onNext: 发送每个 token
                        token -> {
                            try {
                                emitter.send(SseEmitter.event()
                                        .name("message")
                                        .data(token));
                            } catch (IOException e) {
                                log.error("Error sending SSE event", e);
                                emitter.completeWithError(e);
                            }
                        },
                        // onComplete: 完成
                        () -> {
                            try {
                                emitter.send(SseEmitter.event()
                                        .name("complete")
                                        .data("[DONE]"));
                                emitter.complete();
                                log.info("Stream generation completed");
                            } catch (IOException e) {
                                log.error("Error completing SSE", e);
                                emitter.completeWithError(e);
                            }
                        },
                        // onError: 错误处理
                        error -> {
                            log.error("Stream generation error", error);
                            emitter.completeWithError(error);
                        }
                );
            } catch (Exception e) {
                log.error("Unexpected error in stream generation", e);
                emitter.completeWithError(e);
            }
        });

        // 处理客户端断开连接
        emitter.onTimeout(() -> {
            log.warn("SSE connection timeout");
            emitter.complete();
        });

        emitter.onError(throwable -> {
            log.error("SSE error", throwable);
        });

        return emitter;
    }

    /**
     * 健康检查
     */
    @GetMapping("/health")
    @Operation(summary = "健康检查")
    public ApiResponse<String> health() {
        return ApiResponse.success("OK");
    }
}
