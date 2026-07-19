package com.example.demo.logsystem.appender;

import com.example.demo.logsystem.core.LogEvent;
import com.example.demo.logsystem.layout.Layout;
import com.example.demo.logsystem.layout.TextLayout;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * 【装饰器模式】异步Appender装饰器
 * 为任意Appender添加异步写入功能
 * 将日志事件放入阻塞队列，由后台线程负责实际写入
 */
public class AsyncAppender extends AbstractAppender {

    private final Appender wrappedAppender;
    private final BlockingQueue<LogEvent> queue;
    private final Thread workerThread;
    private volatile boolean running = true;

    public AsyncAppender(Appender wrappedAppender) {
        super("Async-" + wrappedAppender.getName(), wrappedAppender.getLayout());
        this.wrappedAppender = wrappedAppender;
        this.queue = new LinkedBlockingQueue<>(10000);

        // 后台写入线程
        workerThread = new Thread(() -> {
            while (running || !queue.isEmpty()) {
                try {
                    LogEvent event = queue.take();
                    wrappedAppender.append(event);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }, "AsyncAppender-Worker");
        workerThread.setDaemon(true);
        workerThread.start();
    }

    @Override
    protected void doAppend(LogEvent event, String formattedMessage) {
        if (!queue.offer(event)) {
            // 队列满时直接同步写入
            wrappedAppender.append(event);
        }
    }

    @Override
    public void close() {
        running = false;
        try {
            workerThread.interrupt();
            workerThread.join(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        wrappedAppender.close();
        super.close();
    }
}
