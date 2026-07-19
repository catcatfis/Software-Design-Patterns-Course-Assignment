package com.example.demo.logsystem.listener;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.core.LogLevel;

/**
 * 【观察者模式 - 具体监听器】控制台日志事件监听器
 * 监听ERROR级别日志并打印告警信息
 */
public class ConsoleLogListener implements LogEventListener {

    private int eventCount = 0;

    @Override
    public void onLogEvent(LogEvent event) {
        eventCount++;
        if (event.getLevel() == LogLevel.ERROR) {
            System.err.println("[LogListener] ALERT - Error detected: " + event.getMessage());
        }
    }

    @Override
    public String getName() {
        return "ConsoleLogListener";
    }

    public int getEventCount() {
        return eventCount;
    }
}
