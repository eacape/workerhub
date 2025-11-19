package com.workerhub.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * AI 生成请求 DTO
 */
@Data
public class GenerateRequest {

    /**
     * 应用类型
     * boss-translator: 老板语翻译器
     * colleague-decoder: 同事潜台词解码器
     * lick-dog-diary: 舔狗日记生成器
     * bug-analyzer: Bug 原因推测机
     * self-comfort: 骗自己开心生成器
     * boss-tone: 老板语气模仿器
     * straight-man: 直男语气翻译器
     * girlfriend-decoder: 女友语录解析机
     * lick-dog-polisher: 舔狗语气润色器
     * fish-excuse: 今日摸鱼理由生成器
     * ai-fortune: AI 占卜机
     * startup-idea: 沙雕创业点子生成器
     */
    @NotBlank(message = "应用类型不能为空")
    private String appType;

    /**
     * 用户输入内容
     */
    @NotBlank(message = "输入内容不能为空")
    @Size(max = 500, message = "输入内容不能超过 500 字符")
    private String input;

    /**
     * 模式/风格（可选）
     */
    private String mode;
}
