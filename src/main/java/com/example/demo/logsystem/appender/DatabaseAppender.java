package com.example.demo.logsystem.appender;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.layout.Layout;
import com.example.demo.logsystem.layout.TextLayout;
import com.example.demo.logsystem.adapter.DatabaseAdapter;

import java.io.PrintWriter;
import java.io.StringWriter;

/**
 * 数据库Appender - 将日志写入MySQL/H2数据库
 * 使用适配器模式访问数据库，支持容错降级到本地文件
 */
public class DatabaseAppender extends AbstractAppender {

    private final DatabaseAdapter dbAdapter;
    private FileAppender fallbackAppender; // 容错降级

    public DatabaseAppender(String name, DatabaseAdapter dbAdapter) {
        super(name, new TextLayout());
        this.dbAdapter = dbAdapter;
    }

    /**
     * 设置降级Appender（当数据库写入失败时自动写入本地文件）
     */
    public void setFallbackAppender(FileAppender fallbackAppender) {
        this.fallbackAppender = fallbackAppender;
    }

    @Override
    protected void doAppend(LogEvent event, String formattedMessage) {
        try {
            String exceptionType = null;
            String exceptionMessage = null;
            String stackTrace = null;

            if (event.getThrowable() != null) {
                exceptionType = event.getThrowable().getClass().getName();
                exceptionMessage = event.getThrowable().getMessage();
                StringWriter sw = new StringWriter();
                event.getThrowable().printStackTrace(new PrintWriter(sw));
                stackTrace = sw.toString();
            }

            dbAdapter.insertLog(
                    event.getTimestamp(),
                    event.getLevel().getName(),
                    event.getLoggerName(),
                    event.getMessage(),
                    event.getThreadName(),
                    exceptionType,
                    exceptionMessage,
                    stackTrace
            );
        } catch (Exception e) {
            System.err.println("[LogSystem] Database write failed, falling back to file: " + e.getMessage());
            // 容错降级：写入本地fallback文件
            if (fallbackAppender != null) {
                fallbackAppender.append(event);
            }
        }
    }

    @Override
    public void close() {
        super.close();
        if (dbAdapter != null) {
            dbAdapter.close();
        }
        if (fallbackAppender != null) {
            fallbackAppender.close();
        }
    }
}
