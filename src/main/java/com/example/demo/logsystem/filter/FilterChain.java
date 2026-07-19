package com.example.demo.logsystem.filter;

import com.example.demo.logsystem.core.LogEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * 【责任链模式】过滤器链
 * 将多个过滤器组合成链，日志事件依次通过所有过滤器
 * 任一过滤器拒绝则该日志事件被过滤掉
 */
public class FilterChain implements Filter {

    private final List<Filter> filters = new ArrayList<>();

    public FilterChain() {}

    public FilterChain(List<Filter> filters) {
        this.filters.addAll(filters);
    }

    /**
     * 添加过滤器到链中
     */
    public FilterChain addFilter(Filter filter) {
        filters.add(filter);
        return this;
    }

    /**
     * 移除过滤器
     */
    public FilterChain removeFilter(Filter filter) {
        filters.remove(filter);
        return this;
    }

    /**
     * 依次通过所有过滤器，全部通过才接受
     */
    @Override
    public boolean accept(LogEvent event) {
        for (Filter filter : filters) {
            if (!filter.accept(event)) {
                return false;
            }
        }
        return true;
    }

    public List<Filter> getFilters() {
        return new ArrayList<>(filters);
    }

    public int size() {
        return filters.size();
    }

    @Override
    public String getName() {
        return "FilterChain(size=" + filters.size() + ")";
    }
}
