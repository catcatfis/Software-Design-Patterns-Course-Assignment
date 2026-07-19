package com.example.demo.logsystem.filter;

import com.example.demo.logsystem.core.LogEvent;

/**
 * 【责任链模式】关键词过滤器
 * 根据关键词过滤日志消息，只包含包含指定关键词的日志
 */
public class KeywordFilter implements Filter {

    private final String keyword;
    private final boolean exclude; // true=排除包含关键词的，false=只保留包含关键词的

    public KeywordFilter(String keyword) {
        this(keyword, false);
    }

    public KeywordFilter(String keyword, boolean exclude) {
        this.keyword = keyword;
        this.exclude = exclude;
    }

    @Override
    public boolean accept(LogEvent event) {
        boolean contains = event.getMessage() != null && event.getMessage().contains(keyword);
        return exclude ? !contains : contains;
    }

    @Override
    public String getName() {
        return "KeywordFilter(keyword=" + keyword + ", exclude=" + exclude + ")";
    }
}
