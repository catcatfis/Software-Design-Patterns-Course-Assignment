package com.example.demo.logsystem.appender;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.layout.Layout;

/**
 * 控制台Appender - 将日志输出到System.out
 */
public class ConsoleAppender extends AbstractAppender {

    public ConsoleAppender(String name, Layout layout) {
        super(name, layout);
    }

    @Override
    protected void doAppend(LogEvent event, String formattedMessage) {
        System.out.println(formattedMessage);
    }
}
