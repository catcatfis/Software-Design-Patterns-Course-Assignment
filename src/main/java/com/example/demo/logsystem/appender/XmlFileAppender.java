package com.example.demo.logsystem.appender;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.layout.XmlLayout;

/**
 * XML文件Appender - 将日志写入XML文件
 * 每条日志记录为一个完整的XML元素
 */
public class XmlFileAppender extends FileAppender {

    private boolean headerWritten = false;

    public XmlFileAppender(String name, String filePath) {
        super(name, new XmlLayout(), filePath);
    }

    @Override
    protected void doAppend(LogEvent event, String formattedMessage) {
        try {
            if (!headerWritten && writer != null) {
                writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
                writer.newLine();
                writer.write("<logEntries>");
                writer.newLine();
                writer.flush();
                headerWritten = true;
            }
        } catch (Exception e) {
            System.err.println("[LogSystem] Failed to write XML header: " + e.getMessage());
        }
        super.doAppend(event, formattedMessage);
    }

    @Override
    public void close() {
        if (writer != null && headerWritten) {
            try {
                writer.write("</logEntries>");
                writer.newLine();
                writer.flush();
            } catch (Exception e) {
                System.err.println("[LogSystem] Failed to write XML footer: " + e.getMessage());
            }
        }
        super.close();
    }
}
