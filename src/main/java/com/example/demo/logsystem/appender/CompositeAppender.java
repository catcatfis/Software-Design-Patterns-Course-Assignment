package com.example.demo.logsystem.appender;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.core.LogLevel;
import com.example.demo.logsystem.filter.Filter;
import com.example.demo.logsystem.layout.Layout;
import com.example.demo.logsystem.layout.TextLayout;

import java.util.ArrayList;
import java.util.List;

/**
 * 【组合模式】组合Appender
 * 同时管理多个输出目标，将日志事件分发到所有子Appender
 */
public class CompositeAppender extends AbstractAppender {

    private final List<Appender> appenders = new ArrayList<>();

    public CompositeAppender(String name) {
        super(name, new TextLayout());
    }

    public CompositeAppender(String name, List<Appender> appenders) {
        super(name, new TextLayout());
        this.appenders.addAll(appenders);
    }

    public void addAppender(Appender appender) {
        appenders.add(appender);
    }

    public void removeAppender(Appender appender) {
        appenders.remove(appender);
    }

    public List<Appender> getAppenders() {
        return new ArrayList<>(appenders);
    }

    @Override
    protected void doAppend(LogEvent event, String formattedMessage) {
        for (Appender appender : appenders) {
            appender.append(event);
        }
    }

    @Override
    public void addFilter(Filter filter) {
        super.addFilter(filter);
        // 组合模式下过滤器也传递给子Appender
        for (Appender appender : appenders) {
            appender.addFilter(filter);
        }
    }

    @Override
    public void close() {
        super.close();
        for (Appender appender : appenders) {
            appender.close();
        }
    }
}
