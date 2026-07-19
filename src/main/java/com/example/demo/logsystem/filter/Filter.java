package com.example.demo.logsystem.filter;

import com.example.demo.logsystem.core.LogEvent;

/**
 * 【责任链模式】日志过滤器接口
 * 定义过滤器的基本契约，多个过滤器组成链式结构依次过滤日志事件
 */
public interface Filter {

    /**
     * 判断日志事件是否通过过滤
     * @return true表示接受（通过），false表示拒绝（过滤掉）
     */
    boolean accept(LogEvent event);

    /**
     * 获取过滤器名称
     */
    String getName();
}
