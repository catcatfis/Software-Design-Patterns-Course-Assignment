package com.example.demo.logsystem.adapter;

import java.sql.*;
import java.time.LocalDateTime;

/**
 * 【适配器模式】JDBC数据库适配器
 * 通过JDBC适配MySQL/H2等关系型数据库的日志写入
 * 支持批量写入和自动建表
 */
public class JDBCAdapter implements DatabaseAdapter {

    private final String url;
    private final String username;
    private final String password;
    private Connection connection;

    public JDBCAdapter(String url, String username, String password) {
        this.url = url;
        this.username = username;
        this.password = password;
    }

    @Override
    public void initialize() {
        try {
            connection = DriverManager.getConnection(url, username, password);
            createTableIfNotExists();
            System.out.println("[LogSystem] Database adapter initialized: " + url);
        } catch (SQLException e) {
            System.err.println("[LogSystem] Failed to initialize database: " + e.getMessage());
        }
    }

    private void createTableIfNotExists() throws SQLException {
        String sql = """
            CREATE TABLE IF NOT EXISTS log_entries (
                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                `timestamp` VARCHAR(30) NOT NULL,
                `level` VARCHAR(10) NOT NULL,
                logger_name VARCHAR(200),
                message TEXT,
                thread_name VARCHAR(100),
                exception_type VARCHAR(500),
                exception_message TEXT,
                stack_trace MEDIUMTEXT,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4
            """;
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        }
    }

    @Override
    public void insertLog(LocalDateTime timestamp, String level, String loggerName,
                          String message, String threadName,
                          String exceptionType, String exceptionMessage, String stackTrace) {
        String sql = "INSERT INTO log_entries (`timestamp`, `level`, logger_name, message, thread_name, " +
                     "exception_type, exception_message, stack_trace) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, timestamp != null ? timestamp.toString() : null);
            pstmt.setString(2, level);
            pstmt.setString(3, loggerName);
            pstmt.setString(4, message);
            pstmt.setString(5, threadName);
            pstmt.setString(6, exceptionType);
            pstmt.setString(7, exceptionMessage);
            pstmt.setString(8, stackTrace);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert log to database: " + e.getMessage(), e);
        }
    }

    @Override
    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("[LogSystem] Failed to close database: " + e.getMessage());
        }
    }

    @Override
    public boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
