package com.example.demo.logsystem.appender;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.layout.Layout;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/**
 * 文件Appender - 将日志写入文本.log文件
 * 支持自动创建目录和文件
 */
public class FileAppender extends AbstractAppender {

    protected final String filePath;
    protected BufferedWriter writer;

    public FileAppender(String name, Layout layout, String filePath) {
        super(name, layout);
        this.filePath = filePath;
        initWriter();
    }

    protected void initWriter() {
        try {
            Path path = Paths.get(filePath);
            Files.createDirectories(path.getParent());
            writer = new BufferedWriter(
                    new OutputStreamWriter(
                            Files.newOutputStream(path,
                                    StandardOpenOption.CREATE,
                                    StandardOpenOption.APPEND),
                            StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.err.println("[LogSystem] Failed to initialize file appender: " + filePath + " - " + e.getMessage());
        }
    }

    @Override
    protected void doAppend(LogEvent event, String formattedMessage) {
        try {
            if (writer != null) {
                writer.write(formattedMessage);
                writer.newLine();
                writer.flush();
            }
        } catch (IOException e) {
            System.err.println("[LogSystem] Failed to write log to file: " + e.getMessage());
        }
    }

    @Override
    public void close() {
        if (writer != null) {
            try {
                writer.flush();
                writer.close();
            } catch (IOException e) {
                System.err.println("[LogSystem] Failed to close file writer: " + e.getMessage());
            }
            writer = null;
        }
        super.close();
    }

    public String getFilePath() {
        return filePath;
    }
}
