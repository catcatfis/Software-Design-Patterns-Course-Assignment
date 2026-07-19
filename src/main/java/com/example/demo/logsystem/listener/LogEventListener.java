package com.example.demo.logsystem.listener;

import com.example.demo.logsystem.core.LogEvent;

/**
 * 【观察者模式】日志事件监听器接口
 * 实现此接口可以监听日志系统中的日志事件
 */
public interface LogEventListener {

    /**
     * 当日志事件发生时被调用
     */
    void onLogEvent(LogEvent event);

    /**
     * 获取监听器名称
     */
    String getName();
}
