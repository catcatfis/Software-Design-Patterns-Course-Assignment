package com.example.demo.logsystem.core;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 日志事件 - 封装一条完整的日志信息
 */
public class LogEvent {
    private final LocalDateTime timestamp;
    private final LogLevel level;
    private final String loggerName;
    private final String message;
    private final String threadName;
    private final Throwable throwable;
    private final Map<String, String> mdcContext;
    private final long costTime; // 方法执行耗时(ms)

    private LogEvent(Builder builder) {
        this.timestamp = builder.timestamp;
        this.level = builder.level;
        this.loggerName = builder.loggerName;
        this.message = builder.message;
        this.threadName = builder.threadName;
        this.throwable = builder.throwable;
        this.mdcContext = builder.mdcContext;
        this.costTime = builder.costTime;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public LogLevel getLevel() { return level; }
    public String getLoggerName() { return loggerName; }
    public String getMessage() { return message; }
    public String getThreadName() { return threadName; }
    public Throwable getThrowable() { return throwable; }
    public Map<String, String> getMdcContext() { return mdcContext; }
    public long getCostTime() { return costTime; }

    /**
     * 【建造者模式】LogEvent.Builder - 用于构建复杂的日志事件对象
     * 通过链式调用设置各个属性，最终调用build()创建不可变的LogEvent
     */
    public static class Builder {
        private LocalDateTime timestamp = LocalDateTime.now();
        private LogLevel level = LogLevel.INFO;
        private String loggerName = "default";
        private String message = "";
        private String threadName = Thread.currentThread().getName();
        private Throwable throwable;
        private Map<String, String> mdcContext;
        private long costTime = -1;

        public Builder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public Builder level(LogLevel level) {
            this.level = level;
            return this;
        }

        public Builder loggerName(String loggerName) {
            this.loggerName = loggerName;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder threadName(String threadName) {
            this.threadName = threadName;
            return this;
        }

        public Builder throwable(Throwable throwable) {
            this.throwable = throwable;
            return this;
        }

        public Builder mdcContext(Map<String, String> mdcContext) {
            this.mdcContext = mdcContext;
            return this;
        }

        public Builder costTime(long costTime) {
            this.costTime = costTime;
            return this;
        }

        /**
         * 构建最终的LogEvent对象
         */
        public LogEvent build() {
            // 自动获取MDC上下文
            if (this.mdcContext == null) {
                this.mdcContext = MDC.getCopyOfContext();
            }
            return new LogEvent(this);
        }
    }

    @Override
    public String toString() {
        return String.format("[%s] [%s] [%s] %s", timestamp, level.getName(), loggerName, message);
    }
}
