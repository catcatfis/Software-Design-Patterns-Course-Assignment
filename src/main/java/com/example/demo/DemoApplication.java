package com.example.demo;

import com.example.demo.calculator.Calculator;
import com.example.demo.logsystem.config.LogConfiguration;
import com.example.demo.logsystem.core.LogManager;

/**
 * 程序入口 - 基于Java的可配置化日志系统 LogSystem
 * 
 * 本项目实现了一个完整的轻量级日志框架，参考Log4j/Logback/SLF4J设计思想
 * 
 * 使用的设计模式（12种）：
 * 1. 单例模式 - LogManager
 * 2. 工厂模式 - AppenderFactory
 * 3. 抽象工厂模式 - LogComponentFactory
 * 4. 策略模式 - Layout (TextLayout/JsonLayout/XmlLayout)
 * 5. 模板方法模式 - AbstractAppender
 * 6. 建造者模式 - LogEvent.Builder
 * 7. 责任链模式 - FilterChain / LevelFilter / KeywordFilter / LoggerNameFilter
 * 8. 观察者模式 - LogEventListener / ConsoleLogListener
 * 9. 适配器模式 - DatabaseAdapter / JDBCAdapter
 * 10. 装饰器模式 - AsyncAppender / RollingAppender
 * 11. 组合模式 - CompositeAppender
 * 12. 外观模式 - Logger
 */
public class DemoApplication {

    public static void main(String[] args) {
        System.out.println("[LogSystem] Starting LogSystem Demo...");

        // 1. 加载配置
        LogConfiguration config = new LogConfiguration();
        config.loadFromClasspath("logsystem.properties");

        // 2. 初始化日志系统
        LogManager logManager = LogManager.getInstance();
        logManager.init(config);

        // 3. 注册JVM关闭钩子，确保资源正确释放
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n[LogSystem] Shutting down...");
            LogManager.getInstance().shutdown();
        }));

        // 4. 启动计算器测试程序
        Calculator calculator = new Calculator();
        calculator.start();

        // 5. 关闭日志系统
        logManager.shutdown();
    }
}
