package com.example.demo.logsystem.appender;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.layout.JsonLayout;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/**
 * JSON文件Appender - 将日志写入JSON文件
 * 每行一条JSON记录，便于日志分析工具解析
 */
public class JsonFileAppender extends FileAppender {

    public JsonFileAppender(String name, String filePath) {
        super(name, new JsonLayout(), filePath);
    }

    @Override
    protected void doAppend(LogEvent event, String formattedMessage) {
        // 每行一条JSON记录
        super.doAppend(event, formattedMessage);
    }
}
