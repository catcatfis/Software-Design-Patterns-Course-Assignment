package l;

public class Logger {
    public void log(String userId, String keyword) {
        System.out.println("记录查询日志 - 用户：" + userId + "，查询关键词：" + keyword + "，查询时间：" + new java.util.Date());
    }
}
