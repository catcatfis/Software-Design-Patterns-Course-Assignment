package com.example.demo.logsystem.factory;

import com.example.demo.logsystem.adapter.DatabaseAdapter;
import com.example.demo.logsystem.adapter.JDBCAdapter;
import com.example.demo.logsystem.appender.*;
import com.example.demo.logsystem.layout.*;

/**
 * 【工厂模式】Appender工厂
 * 根据类型名称创建不同的Appender实例
 * 封装了Appender的创建逻辑，客户端无需知道具体类名
 */
public class AppenderFactory {

    /**
     * 根据类型创建控制台Appender
     */
    public static Appender createConsoleAppender(String name, String layoutType) {
        Layout layout = createLayout(layoutType);
        return new ConsoleAppender(name, layout);
    }

    /**
     * 根据类型创建文件Appender
     */
    public static Appender createFileAppender(String name, String filePath, String layoutType) {
        Layout layout = createLayout(layoutType);
        return new FileAppender(name, layout, filePath);
    }

    /**
     * 创建JSON文件Appender
     */
    public static Appender createJsonFileAppender(String name, String filePath) {
        return new JsonFileAppender(name, filePath);
    }

    /**
     * 创建XML文件Appender
     */
    public static Appender createXmlFileAppender(String name, String filePath) {
        return new XmlFileAppender(name, filePath);
    }

    /**
     * 创建数据库Appender
     */
    public static Appender createDatabaseAppender(String name, DatabaseAdapter adapter) {
        return new DatabaseAppender(name, adapter);
    }

    /**
     * 创建异步Appender装饰器
     */
    public static Appender createAsyncAppender(Appender wrappedAppender) {
        return new AsyncAppender(wrappedAppender);
    }

    /**
     * 创建滚动Appender装饰器
     */
    public static Appender createRollingAppender(String name, String filePath, long maxSizeBytes) {
        return new RollingAppender(name, new TextLayout(), filePath, maxSizeBytes);
    }

    /**
     * 创建组合Appender
     */
    public static CompositeAppender createCompositeAppender(String name) {
        return new CompositeAppender(name);
    }

    /**
     * 根据类型名称创建Layout
     */
    public static Layout createLayout(String layoutType) {
        if (layoutType == null) return new TextLayout();
        return switch (layoutType.toUpperCase()) {
            case "JSON" -> new JsonLayout();
            case "XML" -> new XmlLayout();
            default -> new TextLayout();
        };
    }
}
