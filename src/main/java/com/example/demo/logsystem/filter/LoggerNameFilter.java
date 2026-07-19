package com.example.demo.logsystem.filter;

import com.example.demo.logsystem.core.LogEvent;

/**
 * 【责任链模式】Logger名称过滤器
 * 根据Logger名称过滤日志事件
 */
public class LoggerNameFilter implements Filter {

    private final String loggerNamePrefix;

    public LoggerNameFilter(String loggerNamePrefix) {
        this.loggerNamePrefix = loggerNamePrefix;
    }

    @Override
    public boolean accept(LogEvent event) {
        return event.getLoggerName() != null && event.getLoggerName().startsWith(loggerNamePrefix);
    }

    @Override
    public String getName() {
        return "LoggerNameFilter(prefix=" + loggerNamePrefix + ")";
    }
}
