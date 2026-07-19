package com.example.demo.logsystem.layout;

import com.example.demo.logsystem.core.LogEvent;

/**
 * 【策略模式】日志格式化接口
 * 定义日志格式化的策略，不同实现类提供不同的格式化方式
 */
public interface Layout {

    /**
     * 将日志事件格式化为字符串
     */
    String format(LogEvent event);

    /**
     * 获取布局名称
     */
    String getName();

    /**
     * 获取文件扩展名
     */
    String getFileExtension();
}
