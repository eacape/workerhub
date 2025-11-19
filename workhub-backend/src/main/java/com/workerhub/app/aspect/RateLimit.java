package com.workerhub.app.aspect;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 限流注解
 * 用于标记需要限流的接口
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RateLimit {

    /**
     * 限流 key 类型
     */
    KeyType keyType() default KeyType.IP;

    /**
     * Key 类型枚举
     */
    enum KeyType {
        IP,      // 基于 IP 限流
        USER,    // 基于用户 ID 限流（需要用户系统）
        API      // 基于 API 路径限流
    }
}
