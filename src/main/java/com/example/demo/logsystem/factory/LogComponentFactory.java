package com.example.demo.logsystem.factory;

import com.example.demo.logsystem.adapter.DatabaseAdapter;
import com.example.demo.logsystem.adapter.JDBCAdapter;
import com.example.demo.logsystem.appender.*;
import com.example.demo.logsystem.filter.*;
import com.example.demo.logsystem.layout.*;

import java.util.List;

/**
 * 【抽象工厂模式】日志组件工厂
 * 创建一组相关的日志组件（Appender + Layout + Filter）
 * 根据不同的配置方案（如"文件方案"、"数据库方案"）创建一整套配套组件
 */
public class LogComponentFactory {

    /**
     * 配置方案枚举
     */
    public enum Profile {
        FILE_ONLY,       // 纯文件输出方案
        FILE_AND_DB,     // 文件+数据库方案
        FULL             // 完整方案（文件+JSON+XML+数据库+异步+滚动）
    }

    /**
     * 组件套件 - 一组相关的日志组件
     */
    public static class ComponentSuite {
        public final List<Appender> appenders;
        public final FilterChain filterChain;

        public ComponentSuite(List<Appender> appenders, FilterChain filterChain) {
            this.appenders = appenders;
            this.filterChain = filterChain;
        }
    }

    /**
     * 根据配置方案创建一整套日志组件
     */
    public static ComponentSuite createSuite(Profile profile, LogConfigData config) {
        return switch (profile) {
            case FILE_ONLY -> createFileOnlySuite(config);
            case FILE_AND_DB -> createFileAndDbSuite(config);
            case FULL -> createFullSuite(config);
        };
    }

    private static ComponentSuite createFileOnlySuite(LogConfigData config) {
        CompositeAppender composite = AppenderFactory.createCompositeAppender("file-composite");
        composite.addAppender(AppenderFactory.createFileAppender("text-file", config.logFilePath, "TEXT"));
        composite.addAppender(AppenderFactory.createJsonFileAppender("json-file", config.jsonFilePath));

        FilterChain chain = new FilterChain();
        chain.addFilter(new LevelFilter(config.minLevel));

        return new ComponentSuite(List.of(composite), chain);
    }

    private static ComponentSuite createFileAndDbSuite(LogConfigData config) {
        CompositeAppender composite = AppenderFactory.createCompositeAppender("full-composite");
        composite.addAppender(AppenderFactory.createFileAppender("text-file", config.logFilePath, "TEXT"));
        composite.addAppender(AppenderFactory.createJsonFileAppender("json-file", config.jsonFilePath));
        composite.addAppender(AppenderFactory.createXmlFileAppender("xml-file", config.xmlFilePath));

        if (config.dbEnabled) {
            DatabaseAdapter adapter = new JDBCAdapter(config.dbUrl, config.dbUser, config.dbPassword);
            adapter.initialize();
            DatabaseAppender dbAppender = new DatabaseAppender("db-appender", adapter);
            dbAppender.setFallbackAppender(new FileAppender("fallback", new TextLayout(), config.fallbackFilePath));
            composite.addAppender(dbAppender);
        }

        FilterChain chain = new FilterChain();
        chain.addFilter(new LevelFilter(config.minLevel));

        return new ComponentSuite(List.of(composite), chain);
    }

    private static ComponentSuite createFullSuite(LogConfigData config) {
        CompositeAppender composite = AppenderFactory.createCompositeAppender("full-suite");

        // 文本文件 + 滚动
        Appender rollingAppender = AppenderFactory.createRollingAppender(
                "rolling-text", config.logFilePath, config.rollingMaxSize);
        composite.addAppender(rollingAppender);

        // JSON文件
        composite.addAppender(AppenderFactory.createJsonFileAppender("json-file", config.jsonFilePath));

        // XML文件
        composite.addAppender(AppenderFactory.createXmlFileAppender("xml-file", config.xmlFilePath));

        // 控制台
        composite.addAppender(AppenderFactory.createConsoleAppender("console", "TEXT"));

        // 数据库 + 异步
        if (config.dbEnabled) {
            DatabaseAdapter adapter = new JDBCAdapter(config.dbUrl, config.dbUser, config.dbPassword);
            adapter.initialize();
            DatabaseAppender dbAppender = new DatabaseAppender("db-appender", adapter);
            dbAppender.setFallbackAppender(new FileAppender("fallback", new TextLayout(), config.fallbackFilePath));

            if (config.asyncEnabled) {
                composite.addAppender(AppenderFactory.createAsyncAppender(dbAppender));
            } else {
                composite.addAppender(dbAppender);
            }
        }

        FilterChain chain = new FilterChain();
        chain.addFilter(new LevelFilter(config.minLevel));

        return new ComponentSuite(List.of(composite), chain);
    }

    /**
     * 配置数据对象
     */
    public static class LogConfigData {
        public com.example.demo.logsystem.core.LogLevel minLevel = com.example.demo.logsystem.core.LogLevel.TRACE;
        public String logFilePath = "logs/app.log";
        public String jsonFilePath = "logs/app.json";
        public String xmlFilePath = "logs/app.xml";
        public String fallbackFilePath = "logs/fallback.log";
        public boolean dbEnabled = false;
        public String dbUrl = "";
        public String dbUser = "";
        public String dbPassword = "";
        public boolean asyncEnabled = false;
        public long rollingMaxSize = 10 * 1024 * 1024; // 10MB
    }
}
