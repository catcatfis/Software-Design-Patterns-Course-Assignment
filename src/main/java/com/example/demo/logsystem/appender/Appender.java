package com.example.demo.logsystem.appender;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.core.LogLevel;
import com.example.demo.logsystem.filter.Filter;
import com.example.demo.logsystem.layout.Layout;

/**
 * Appender接口 - 定义日志输出目标的基本契约
 */
public interface Appender {

    /**
     * 追加一条日志事件
     */
    void append(LogEvent event);

    /**
     * 添加过滤器
     */
    void addFilter(Filter filter);

    /**
     * 设置日志级别阈值
     */
    void setThreshold(LogLevel level);

    /**
     * 获取日志级别阈值
     */
    LogLevel getThreshold();

    /**
     * 获取Appender名称
     */
    String getName();

    /**
     * 获取布局格式
     */
    Layout getLayout();

    /**
     * 关闭Appender，释放资源
     */
    void close();

    /**
     * 是否已关闭
     */
    boolean isClosed();
}
