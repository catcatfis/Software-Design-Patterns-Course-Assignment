package com.example.demo.logsystem.layout;

import com.example.demo.logsystem.core.LogEvent;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * 【策略模式 - 具体策略】JSON格式化布局
 * 将日志事件格式化为JSON格式字符串
 */
public class JsonLayout implements Layout {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    @Override
    public String format(LogEvent event) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"timestamp\":\"").append(escape(event.getTimestamp().format(FORMATTER))).append("\"");
        sb.append(",\"level\":\"").append(event.getLevel().getName()).append("\"");
        sb.append(",\"thread\":\"").append(escape(event.getThreadName())).append("\"");
        sb.append(",\"logger\":\"").append(escape(event.getLoggerName())).append("\"");
        sb.append(",\"message\":\"").append(escape(event.getMessage())).append("\"");

        if (event.getCostTime() >= 0) {
            sb.append(",\"costTime\":").append(event.getCostTime());
        }

        // MDC上下文
        Map<String, String> mdc = event.getMdcContext();
        if (mdc != null && !mdc.isEmpty()) {
            sb.append(",\"mdc\":{");
            boolean first = true;
            for (Map.Entry<String, String> entry : mdc.entrySet()) {
                if (!first) sb.append(",");
                sb.append("\"").append(escape(entry.getKey())).append("\":\"")
                  .append(escape(entry.getValue())).append("\"");
                first = false;
            }
            sb.append("}");
        }

        // 异常信息
        if (event.getThrowable() != null) {
            sb.append(",\"exception\":{");
            sb.append("\"type\":\"").append(escape(event.getThrowable().getClass().getName())).append("\"");
            sb.append(",\"message\":\"").append(escape(event.getThrowable().getMessage())).append("\"");
            StringWriter sw = new StringWriter();
            event.getThrowable().printStackTrace(new PrintWriter(sw));
            sb.append(",\"stackTrace\":\"").append(escape(sw.toString())).append("\"");
            sb.append("}");
        }

        sb.append("}");
        return sb.toString();
    }

    private String escape(String s) {
        if (s == null) return "null";
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    @Override
    public String getName() { return "JSON"; }

    @Override
    public String getFileExtension() { return ".json"; }
}
