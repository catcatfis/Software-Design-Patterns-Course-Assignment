package com.example.demo.logsystem.appender;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.core.LogLevel;
import com.example.demo.logsystem.filter.Filter;
import com.example.demo.logsystem.layout.Layout;

import java.util.ArrayList;
import java.util.List;

/**
 * 【模板方法模式】抽象Appender基类
 * 定义日志写入的基本流程模板:
 *   1. 检查日志级别 → 2. 通过过滤器链 → 3. 格式化日志 → 4. 执行具体写入 → 5. 通知监听器
 * 子类只需实现 doAppend() 方法完成具体的写入逻辑
 */
public abstract class AbstractAppender implements Appender {

    protected String name;
    protected Layout layout;
    protected LogLevel threshold = LogLevel.TRACE; // 默认接受所有级别
    protected final List<Filter> filters = new ArrayList<>();
    protected volatile boolean closed = false;

    public AbstractAppender(String name, Layout layout) {
        this.name = name;
        this.layout = layout;
    }

    /**
     * 【模板方法】定义日志追加的完整流程
     * 子类不应覆盖此方法，而应实现doAppend()
     */
    @Override
    public final void append(LogEvent event) {
        if (closed) return;

        // 步骤1: 检查日志级别阈值
        if (!isLevelAccepted(event.getLevel())) {
            return;
        }

        // 步骤2: 过滤器链判断
        if (!isAcceptedByFilters(event)) {
            return;
        }

        // 步骤3: 使用Layout格式化日志
        String formatted = formatEvent(event);

        // 步骤4: 执行具体的写入操作（由子类实现）
        doAppend(event, formatted);

        // 步骤5: 通知监听器（钩子方法）
        onAppendComplete(event);
    }

    /**
     * 格式化日志事件（可由子类覆盖以自定义格式化行为）
     */
    protected String formatEvent(LogEvent event) {
        return layout != null ? layout.format(event) : event.toString();
    }

    /**
     * 【抽象方法】子类实现具体的日志写入逻辑
     */
    protected abstract void doAppend(LogEvent event, String formattedMessage);

    /**
     * 【钩子方法】日志写入完成后的回调，子类可覆盖
     */
    protected void onAppendComplete(LogEvent event) {
        // 默认无操作
    }

    /**
     * 检查日志级别是否达到阈值
     */
    protected boolean isLevelAccepted(LogLevel level) {
        return level.isLoggable(threshold);
    }

    /**
     * 通过过滤器链检查
     */
    protected boolean isAcceptedByFilters(LogEvent event) {
        for (Filter filter : filters) {
            if (!filter.accept(event)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void addFilter(Filter filter) {
        filters.add(filter);
    }

    @Override
    public void setThreshold(LogLevel level) {
        this.threshold = level;
    }

    @Override
    public LogLevel getThreshold() {
        return threshold;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Layout getLayout() {
        return layout;
    }

    @Override
    public void close() {
        closed = true;
    }

    @Override
    public boolean isClosed() {
        return closed;
    }
}
