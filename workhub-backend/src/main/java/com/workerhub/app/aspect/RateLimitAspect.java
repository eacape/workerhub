package com.workerhub.app.aspect;

import com.workerhub.app.exception.RateLimitExceededException;
import com.workerhub.app.service.RateLimiterService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * 限流切面
 * 拦截带有 @RateLimit 注解的方法
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class RateLimitAspect {

    private final RateLimiterService rateLimiterService;

    @Around("@annotation(rateLimit)")
    public Object checkRateLimit(ProceedingJoinPoint pjp, RateLimit rateLimit) throws Throwable {
        ServletRequestAttributes attributes =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attributes == null) {
            return pjp.proceed();
        }

        HttpServletRequest request = attributes.getRequest();
        String key = getKey(request, rateLimit.keyType());

        // 检查限流
        if (!rateLimiterService.allowRequest(key)) {
            log.warn("Rate limit exceeded for key: {}, type: {}", key, rateLimit.keyType());
            throw new RateLimitExceededException("请求过于频繁，请稍后再试");
        }

        return pjp.proceed();
    }

    /**
     * 根据 key 类型获取限流 key
     */
    private String getKey(HttpServletRequest request, RateLimit.KeyType keyType) {
        return switch (keyType) {
            case IP -> getClientIP(request);
            case USER -> getUserId(request);
            case API -> request.getRequestURI();
        };
    }

    /**
     * 获取客户端真实 IP
     */
    private String getClientIP(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        // 如果是多个 IP，取第一个
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip != null ? ip : "unknown";
    }

    /**
     * 获取用户 ID（暂时返回 IP，后续实现用户系统后可修改）
     */
    private String getUserId(HttpServletRequest request) {
        // TODO: 从 session 或 JWT token 中获取用户 ID
        return getClientIP(request);
    }
}
