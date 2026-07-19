package com.example.demo.logsystem.layout;

import com.example.demo.logsystem.core.LogEvent;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * 【策略模式 - 具体策略】普通文本格式化布局
 * 输出格式: [时间] [级别] [线程] [Logger名] [traceId=xxx] 消息内容
 */
public class TextLayout implements Layout {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    @Override
    public String format(LogEvent event) {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(event.getTimestamp().format(FORMATTER)).append("] ");
        sb.append("[").append(padLevel(event.getLevel().getName())).append("] ");
        sb.append("[").append(event.getThreadName()).append("] ");
        sb.append("[").append(event.getLoggerName()).append("] ");

        // MDC上下文信息
        Map<String, String> mdc = event.getMdcContext();
        if (mdc != null && !mdc.isEmpty()) {
            sb.append("[");
            boolean first = true;
            for (Map.Entry<String, String> entry : mdc.entrySet()) {
                if (!first) sb.append(", ");
                sb.append(entry.getKey()).append("=").append(entry.getValue());
                first = false;
            }
            sb.append("] ");
        }

        sb.append(event.getMessage());

        // 耗时信息
        if (event.getCostTime() >= 0) {
            sb.append(" (costTime=").append(event.getCostTime()).append("ms)");
        }

        // 异常堆栈
        if (event.getThrowable() != null) {
            sb.append("\n");
            StringWriter sw = new StringWriter();
            event.getThrowable().printStackTrace(new PrintWriter(sw));
            sb.append(sw.toString());
        }

        return sb.toString();
    }

    private String padLevel(String level) {
        return String.format("%-5s", level);
    }

    @Override
    public String getName() { return "TEXT"; }

    @Override
    public String getFileExtension() { return ".log"; }
}
