package com.example.demo.logsystem.core;

import java.util.HashMap;
import java.util.Map;

/**
 * MDC (Mapped Diagnostic Context) 日志上下文
 * 基于ThreadLocal实现线程安全的日志上下文信息传递
 * 支持traceId、userId、operationId等上下文信息
 */
public class MDC {

    private static final ThreadLocal<Map<String, String>> CONTEXT =
            ThreadLocal.withInitial(HashMap::new);

    /**
     * 设置上下文键值对
     */
    public static void put(String key, String value) {
        CONTEXT.get().put(key, value);
    }

    /**
     * 获取上下文值
     */
    public static String get(String key) {
        return CONTEXT.get().get(key);
    }

    /**
     * 移除上下文键
     */
    public static void remove(String key) {
        CONTEXT.get().remove(key);
    }

    /**
     * 获取当前上下文的副本（防止外部修改）
     */
    public static Map<String, String> getCopyOfContext() {
        return new HashMap<>(CONTEXT.get());
    }

    /**
     * 清空当前线程的上下文
     */
    public static void clear() {
        CONTEXT.get().clear();
    }
}
