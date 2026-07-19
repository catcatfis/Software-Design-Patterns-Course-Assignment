package com.example.demo.logsystem.adapter;

import java.time.LocalDateTime;

/**
 * 【适配器模式】数据库适配器接口
 * 定义数据库写入日志的统一接口，屏蔽不同数据库实现的差异
 */
public interface DatabaseAdapter {

    /**
     * 插入一条日志记录
     */
    void insertLog(LocalDateTime timestamp, String level, String loggerName,
                   String message, String threadName,
                   String exceptionType, String exceptionMessage, String stackTrace);

    /**
     * 初始化数据库连接和表结构
     */
    void initialize();

    /**
     * 关闭数据库连接
     */
    void close();

    /**
     * 检查连接是否可用
     */
    boolean isConnected();
}
