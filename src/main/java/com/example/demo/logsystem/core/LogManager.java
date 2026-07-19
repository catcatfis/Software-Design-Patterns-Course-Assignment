package com.example.demo.logsystem.core;

import com.example.demo.logsystem.appender.Appender;
import com.example.demo.logsystem.config.LogConfiguration;
import com.example.demo.logsystem.factory.AppenderFactory;
import com.example.demo.logsystem.factory.LogComponentFactory;
import com.example.demo.logsystem.filter.FilterChain;
import com.example.demo.logsystem.listener.ConsoleLogListener;
import com.example.demo.logsystem.listener.LogEventListener;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LogManager {

    // 【单例模式】双重检查锁
    private static volatile LogManager instance;

    private final Map<String, Logger> loggers = new ConcurrentHashMap<>();
    private LogConfiguration configuration;
    private final List<LogEventListener> globalListeners = new java.util.ArrayList<>();
    private boolean initialized = false;

    private LogManager() {
    }

    public static LogManager getInstance() {
        if (instance == null) {
            synchronized (LogManager.class) {
                if (instance == null) {
                    instance = new LogManager();
                }
            }
        }
        return instance;
    }

    public synchronized void init(LogConfiguration config) {
        this.configuration = config;

        LogComponentFactory.LogConfigData configData = config.toConfigData();
        LogComponentFactory.Profile profile = config.getProfile();

        // 使用抽象工厂创建组件套件
        LogComponentFactory.ComponentSuite suite = LogComponentFactory.createSuite(profile, configData);

        // 添加控制台Appender（如果配置启用）
        if (config.isConsoleEnabled()) {
            Appender consoleAppender = AppenderFactory.createConsoleAppender("console", "TEXT");
            for (Appender appender : suite.appenders) {
                if (appender instanceof com.example.demo.logsystem.appender.CompositeAppender composite) {
                    composite.addAppender(consoleAppender);
                }
            }
        }

        // 创建默认Logger
        Logger rootLogger = new Logger("root");
        for (Appender appender : suite.appenders) {
            rootLogger.addAppender(appender);
        }
        rootLogger.setFilterChain(suite.filterChain);

        // 添加全局监听器
        ConsoleLogListener consoleListener = new ConsoleLogListener();
        rootLogger.addListener(consoleListener);
        for (LogEventListener listener : globalListeners) {
            rootLogger.addListener(listener);
        }

        loggers.put("root", rootLogger);
        initialized = true;

        System.out.println("[LogSystem] LogManager initialized with profile: " + profile);
    }

    public Logger getLogger(String name) {
        return loggers.computeIfAbsent(name, k -> {
            Logger logger = new Logger(k);
            // 复制root logger的配置
            Logger rootLogger = loggers.get("root");
            if (rootLogger != null) {
                for (Appender appender : rootLogger.getAppenders()) {
                    logger.addAppender(appender);
                }
                for (LogEventListener listener : globalListeners) {
                    logger.addListener(listener);
                }
            }
            return logger;
        });
    }

    public Logger getRootLogger() {
        return getLogger("root");
    }

    public void addGlobalListener(LogEventListener listener) {
        globalListeners.add(listener);
        for (Logger logger : loggers.values()) {
            logger.addListener(listener);
        }
    }

    public void shutdown() {
        for (Logger logger : loggers.values()) {
            logger.close();
        }
        loggers.clear();
        initialized = false;
        System.out.println("[LogSystem] LogManager shutdown complete");
    }

    public boolean isInitialized() {
        return initialized;
    }

    public LogConfiguration getConfiguration() {
        return configuration;
    }

    // 用于测试重置单例（仅测试用）
    static void resetInstance() {
        synchronized (LogManager.class) {
            if (instance != null) {
                instance.shutdown();
            }
            instance = null;
        }
    }
}
