package com.example.demo.logsystem.core;

/**
 * 日志级别枚举 - 定义五种日志级别及其优先级
 * 数值越小，优先级越高
 */
public enum LogLevel {
    TRACE(0, "TRACE"),
    DEBUG(1, "DEBUG"),
    INFO(2, "INFO"),
    WARN(3, "WARN"),
    ERROR(4, "ERROR");

    private final int level;
    private final String name;

    LogLevel(int level, String name) {
        this.level = level;
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public String getName() {
        return name;
    }

    /**
     * 判断当前级别是否应该输出（当前级别 >= 配置的最低级别）
     */
    public boolean isLoggable(LogLevel minLevel) {
        return this.level >= minLevel.level;
    }

    public static LogLevel fromString(String name) {
        for (LogLevel level : values()) {
            if (level.name.equalsIgnoreCase(name)) {
                return level;
            }
        }
        return INFO; // 默认INFO
    }
}
