package com.example.demo.logsystem.layout;

import com.example.demo.logsystem.core.LogEvent;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.format.DateTimeFormatter;
import java.util.Map;

/**
 * 【策略模式 - 具体策略】XML格式化布局
 * 将日志事件格式化为XML格式字符串
 */
public class XmlLayout implements Layout {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    @Override
    public String format(LogEvent event) {
        StringBuilder sb = new StringBuilder();
        sb.append("<logEvent>\n");
        sb.append("  <timestamp>").append(escapeXml(event.getTimestamp().format(FORMATTER))).append("</timestamp>\n");
        sb.append("  <level>").append(event.getLevel().getName()).append("</level>\n");
        sb.append("  <thread>").append(escapeXml(event.getThreadName())).append("</thread>\n");
        sb.append("  <logger>").append(escapeXml(event.getLoggerName())).append("</logger>\n");
        sb.append("  <message>").append(escapeXml(event.getMessage())).append("</message>\n");

        if (event.getCostTime() >= 0) {
            sb.append("  <costTime>").append(event.getCostTime()).append("</costTime>\n");
        }

        // MDC上下文
        Map<String, String> mdc = event.getMdcContext();
        if (mdc != null && !mdc.isEmpty()) {
            sb.append("  <mdc>\n");
            for (Map.Entry<String, String> entry : mdc.entrySet()) {
                sb.append("    <").append(entry.getKey()).append(">")
                  .append(escapeXml(entry.getValue()))
                  .append("</").append(entry.getKey()).append(">\n");
            }
            sb.append("  </mdc>\n");
        }

        // 异常信息
        if (event.getThrowable() != null) {
            sb.append("  <exception>\n");
            sb.append("    <type>").append(escapeXml(event.getThrowable().getClass().getName())).append("</type>\n");
            sb.append("    <message>").append(escapeXml(event.getThrowable().getMessage())).append("</message>\n");
            StringWriter sw = new StringWriter();
            event.getThrowable().printStackTrace(new PrintWriter(sw));
            sb.append("    <stackTrace><![CDATA[").append(sw.toString()).append("]]></stackTrace>\n");
            sb.append("  </exception>\n");
        }

        sb.append("</logEvent>");
        return sb.toString();
    }

    private String escapeXml(String s) {
        if (s == null) return "null";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

    @Override
    public String getName() { return "XML"; }

    @Override
    public String getFileExtension() { return ".xml"; }
}
