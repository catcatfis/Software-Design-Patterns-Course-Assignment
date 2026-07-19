package com.example.demo.logsystem.config;

import com.example.demo.logsystem.core.LogLevel;
import com.example.demo.logsystem.factory.LogComponentFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * 日志配置管理器
 * 从properties配置文件加载日志系统配置
 * 支持配置项：日志级别、输出路径、数据库连接、异步写入、日志轮转等
 */
public class LogConfiguration {

    private final Properties properties;

    // 配置键常量
    public static final String KEY_LOG_LEVEL = "logsystem.level";
    public static final String KEY_LOG_FILE = "logsystem.file.path";
    public static final String KEY_JSON_FILE = "logsystem.json.path";
    public static final String KEY_XML_FILE = "logsystem.xml.path";
    public static final String KEY_FALLBACK_FILE = "logsystem.fallback.path";
    public static final String KEY_DB_ENABLED = "logsystem.db.enabled";
    public static final String KEY_DB_URL = "logsystem.db.url";
    public static final String KEY_DB_USER = "logsystem.db.username";
    public static final String KEY_DB_PASSWORD = "logsystem.db.password";
    public static final String KEY_ASYNC_ENABLED = "logsystem.async.enabled";
    public static final String KEY_ROLLING_SIZE = "logsystem.rolling.maxSize";
    public static final String KEY_PROFILE = "logsystem.profile";
    public static final String KEY_CONSOLE_ENABLED = "logsystem.console.enabled";

    public LogConfiguration() {
        this.properties = new Properties();
    }

    /**
     * 从类路径加载配置文件
     */
    public void loadFromClasspath(String resourceName) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (is != null) {
                properties.load(is);
                System.out.println("[LogSystem] Configuration loaded from classpath: " + resourceName);
            } else {
                System.err.println("[LogSystem] Config file not found in classpath: " + resourceName + ", using defaults");
            }
        } catch (IOException e) {
            System.err.println("[LogSystem] Failed to load config: " + e.getMessage());
        }
    }

    /**
     * 从文件系统加载配置文件
     */
    public void loadFromFile(String filePath) {
        try (InputStream is = new FileInputStream(filePath)) {
            properties.load(is);
            System.out.println("[LogSystem] Configuration loaded from file: " + filePath);
        } catch (IOException e) {
            System.err.println("[LogSystem] Failed to load config file: " + e.getMessage());
        }
    }

    public String getString(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public boolean getBoolean(String key, boolean defaultValue) {
        String val = properties.getProperty(key);
        if (val == null) return defaultValue;
        return Boolean.parseBoolean(val);
    }

    public long getLong(String key, long defaultValue) {
        String val = properties.getProperty(key);
        if (val == null) return defaultValue;
        try {
            return Long.parseLong(val);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     * 将配置转换为LogConfigData对象
     */
    public LogComponentFactory.LogConfigData toConfigData() {
        LogComponentFactory.LogConfigData data = new LogComponentFactory.LogConfigData();
        data.minLevel = LogLevel.fromString(getString(KEY_LOG_LEVEL, "TRACE"));
        data.logFilePath = getString(KEY_LOG_FILE, "logs/app.log");
        data.jsonFilePath = getString(KEY_JSON_FILE, "logs/app.json");
        data.xmlFilePath = getString(KEY_XML_FILE, "logs/app.xml");
        data.fallbackFilePath = getString(KEY_FALLBACK_FILE, "logs/fallback.log");
        data.dbEnabled = getBoolean(KEY_DB_ENABLED, false);
        data.dbUrl = getString(KEY_DB_URL, "");
        data.dbUser = getString(KEY_DB_USER, "");
        data.dbPassword = getString(KEY_DB_PASSWORD, "");
        data.asyncEnabled = getBoolean(KEY_ASYNC_ENABLED, false);
        data.rollingMaxSize = getLong(KEY_ROLLING_SIZE, 10 * 1024 * 1024);
        return data;
    }

    /**
     * 获取配置的Profile
     */
    public LogComponentFactory.Profile getProfile() {
        String profile = getString(KEY_PROFILE, "FULL");
        try {
            return LogComponentFactory.Profile.valueOf(profile.toUpperCase());
        } catch (IllegalArgumentException e) {
            return LogComponentFactory.Profile.FULL;
        }
    }

    /**
     * 是否启用控制台输出
     */
    public boolean isConsoleEnabled() {
        return getBoolean(KEY_CONSOLE_ENABLED, true);
    }
}
