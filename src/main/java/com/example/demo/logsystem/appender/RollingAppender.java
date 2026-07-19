package com.example.demo.logsystem.appender;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.layout.Layout;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 【装饰器模式】滚动日志Appender装饰器
 * 为文件Appender添加日志轮转功能
 * 支持按文件大小进行日志切分
 */
public class RollingAppender extends AbstractAppender {

    private final String baseFilePath;
    private final long maxSizeBytes;
    private int fileIndex = 0;
    private BufferedWriter writer;
    private long currentSize = 0;

    public RollingAppender(String name, Layout layout, String baseFilePath, long maxSizeBytes) {
        super(name, layout);
        this.baseFilePath = baseFilePath;
        this.maxSizeBytes = maxSizeBytes;
        openNewFile();
    }

    private void openNewFile() {
        try {
            closeWriter();
            String fileName;
            if (fileIndex == 0) {
                fileName = baseFilePath;
            } else {
                int dotIndex = baseFilePath.lastIndexOf('.');
                if (dotIndex > 0) {
                    fileName = baseFilePath.substring(0, dotIndex) + "." + fileIndex + baseFilePath.substring(dotIndex);
                } else {
                    fileName = baseFilePath + "." + fileIndex;
                }
            }
            Path path = Paths.get(fileName);
            Files.createDirectories(path.getParent());
            writer = new BufferedWriter(
                    new OutputStreamWriter(
                            Files.newOutputStream(path, StandardOpenOption.CREATE, StandardOpenOption.APPEND),
                            StandardCharsets.UTF_8));
            currentSize = Files.exists(path) ? Files.size(path) : 0;
        } catch (IOException e) {
            System.err.println("[LogSystem] Failed to open rolling file: " + e.getMessage());
        }
    }

    private void closeWriter() {
        if (writer != null) {
            try {
                writer.flush();
                writer.close();
            } catch (IOException e) {
                // ignore
            }
            writer = null;
        }
    }

    @Override
    protected void doAppend(LogEvent event, String formattedMessage) {
        try {
            if (writer != null) {
                String line = formattedMessage + System.lineSeparator();
                writer.write(line);
                writer.flush();
                currentSize += line.getBytes(StandardCharsets.UTF_8).length;

                // 超过大小限制，滚动到新文件
                if (currentSize >= maxSizeBytes) {
                    fileIndex++;
                    openNewFile();
                }
            }
        } catch (IOException e) {
            System.err.println("[LogSystem] Failed to write rolling log: " + e.getMessage());
        }
    }

    @Override
    public void close() {
        super.close();
        closeWriter();
    }
}
