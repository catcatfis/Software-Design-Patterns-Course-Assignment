package com.example.demo.logsystem.core;

import com.example.demo.logsystem.appender.Appender;
import com.example.demo.logsystem.filter.FilterChain;
import com.example.demo.logsystem.listener.LogEventListener;

import java.util.ArrayList;
import java.util.List;

/**
 * 【外观模式】Logger类
 * 为业务程序提供简单的日志调用入口
 * 内部封装了LogEvent构建、Appender分发、Listener通知等复杂逻辑
 */
public class Logger {
    private final String name;
    private final List<Appender> appenders = new ArrayList<>();
    private final List<LogEventListener> listeners = new ArrayList<>();
    private FilterChain filterChain;
    public Logger(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    // ==================== 外观API：对外提供简单的日志方法 ====================
    public void trace(String message) {
        log(LogLevel.TRACE, message, null);
    }
    public void debug(String message) {
        log(LogLevel.DEBUG, message, null);
    }
    public void info(String message) {
        log(LogLevel.INFO, message, null);
    }
    public void warn(String message) {
        log(LogLevel.WARN, message, null);
    }
    public void warn(String message, Throwable t) {
        log(LogLevel.WARN, message, t);
    }
    public void error(String message) {
        log(LogLevel.ERROR, message, null);
    }
    public void error(String message, Throwable t) {
        log(LogLevel.ERROR, message, t);
    }
    public void infoWithCostTime(String message, long costTimeMs) {
        LogEvent event = new LogEvent.Builder()
                .level(LogLevel.INFO)
                .loggerName(name)
                .message(message)
                .costTime(costTimeMs)
                .build();
        dispatchEvent(event);
    }
    private void log(LogLevel level, String message, Throwable t) {
        LogEvent event = new LogEvent.Builder()
                .level(level)
                .loggerName(name)
                .message(message)
                .throwable(t)
                .build();
        dispatchEvent(event);
    }

    private void dispatchEvent(LogEvent event) {
        // 过滤器链检查
        if (filterChain != null && !filterChain.accept(event)) {
            return;
        }

        // 通知监听器（观察者模式）
        for (LogEventListener listener : listeners) {
            try {
                listener.onLogEvent(event);
            } catch (Exception e) {
                System.err.println("[LogSystem] Listener error: " + e.getMessage());
            }
        }

        // 分发到所有Appender
        for (Appender appender : appenders) {
            appender.append(event);
        }
    }

    // ==================== 配置方法 ====================

    public void addAppender(Appender appender) {
        appenders.add(appender);
    }

    public void removeAppender(Appender appender) {
        appenders.remove(appender);
    }

    public void addListener(LogEventListener listener) {
        listeners.add(listener);
    }

    public void removeListener(LogEventListener listener) {
        listeners.remove(listener);
    }

    public void setFilterChain(FilterChain filterChain) {
        this.filterChain = filterChain;
    }

    public List<Appender> getAppenders() {
        return appenders;
    }

    /**
     * 关闭Logger及其所有Appender
     */
    public void close() {
        for (Appender appender : appenders) {
            appender.close();
        }
    }
}
