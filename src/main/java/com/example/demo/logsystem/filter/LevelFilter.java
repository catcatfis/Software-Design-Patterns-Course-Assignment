package com.example.demo.logsystem.filter;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.core.LogLevel;

/**
 * 【责任链模式】日志级别过滤器
 * 根据配置的最低日志级别过滤日志事件
 */
public class LevelFilter implements Filter {

    private final LogLevel minLevel;

    public LevelFilter(LogLevel minLevel) {
        this.minLevel = minLevel;
    }

    @Override
    public boolean accept(LogEvent event) {
        return event.getLevel().isLoggable(minLevel);
    }

    @Override
    public String getName() {
        return "LevelFilter(min=" + minLevel.getName() + ")";
    }
}
