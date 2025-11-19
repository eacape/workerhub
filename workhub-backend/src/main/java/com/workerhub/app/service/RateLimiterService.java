package com.workerhub.app.service;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 限流服务
 * 使用 Bucket4j 实现令牌桶算法
 */
@Slf4j
@Service
public class RateLimiterService {

    @Value("${rate-limit.enabled}")
    private boolean enabled;

    @Value("${rate-limit.ip.capacity}")
    private long ipCapacity;

    @Value("${rate-limit.ip.refill-tokens}")
    private long ipRefillTokens;

    @Value("${rate-limit.ip.refill-period}")
    private Duration ipRefillPeriod;

    @Value("${rate-limit.global.capacity}")
    private long globalCapacity;

    @Value("${rate-limit.global.refill-tokens}")
    private long globalRefillTokens;

    @Value("${rate-limit.global.refill-period}")
    private Duration globalRefillPeriod;

    // 存储每个 IP 的令牌桶
    private final Map<String, Bucket> ipBuckets = new ConcurrentHashMap<>();

    // 全局令牌桶
    private Bucket globalBucket;

    /**
     * 初始化全局令牌桶
     */
    public void init() {
        if (enabled) {
            globalBucket = createBucket(globalCapacity, globalRefillTokens, globalRefillPeriod);
            log.info("Rate limiter initialized - IP: {}/{}, Global: {}/{}",
                    ipCapacity, ipRefillPeriod, globalCapacity, globalRefillPeriod);
        }
    }

    /**
     * 检查是否允许请求（IP 级别）
     */
    public boolean allowRequest(String key) {
        if (!enabled) {
            return true;
        }

        // 初始化全局桶（懒加载）
        if (globalBucket == null) {
            init();
        }

        // 先检查全局限流
        if (!globalBucket.tryConsume(1)) {
            log.warn("Global rate limit exceeded");
            return false;
        }

        // 再检查 IP 级别限流
        Bucket bucket = resolveBucket(key);
        boolean allowed = bucket.tryConsume(1);

        if (!allowed) {
            log.warn("IP rate limit exceeded for key: {}", key);
        }

        return allowed;
    }

    /**
     * 获取或创建 IP 对应的令牌桶
     */
    private Bucket resolveBucket(String key) {
        return ipBuckets.computeIfAbsent(key, k ->
                createBucket(ipCapacity, ipRefillTokens, ipRefillPeriod)
        );
    }

    /**
     * 创建令牌桶
     */
    private Bucket createBucket(long capacity, long refillTokens, Duration period) {
        Bandwidth limit = Bandwidth.classic(capacity, Refill.intervally(refillTokens, period));
        return Bucket.builder()
                .addLimit(limit)
                .build();
    }

    /**
     * 获取剩余令牌数
     */
    public long getAvailableTokens(String key) {
        if (!enabled) {
            return Long.MAX_VALUE;
        }
        Bucket bucket = ipBuckets.get(key);
        return bucket != null ? bucket.getAvailableTokens() : ipCapacity;
    }

    /**
     * 清理过期的令牌桶（可定期调用）
     */
    public void cleanup() {
        // 简单的清理策略：清空所有桶
        // 实际生产环境可以基于 LRU 或时间戳
        ipBuckets.clear();
        log.info("Rate limiter buckets cleaned up");
    }
}
