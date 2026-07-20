package l;

public class Client {
    public static void main(String[] args) {
        Searcher searcher = new ProxySearcher();
        System.out.println("=== 测试1：合法用户查询 ===");
        String result1 = searcher.doSearch("user001", "市场竞争分析");
        System.out.println("查询结果：" + result1);
        System.out.println();
        System.out.println("=== 测试2：合法用户再次查询 ===");
        String result2 = searcher.doSearch("user002", "行业投资报告");
        System.out.println("查询结果：" + result2);
        System.out.println();
        System.out.println("=== 测试3：非法用户查询（空用户ID）===");
        String result3 = searcher.doSearch("", "商业机密");
        System.out.println("查询结果：" + result3);
        System.out.println();
        System.out.println("=== 测试4：非法用户查询（null用户ID）===");
        String result4 = searcher.doSearch(null, "商业机密");
        System.out.println("查询结果：" + result4);
    }
}
