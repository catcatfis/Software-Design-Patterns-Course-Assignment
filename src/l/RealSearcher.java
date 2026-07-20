package l;

public class RealSearcher implements Searcher {
    @Override
    public String doSearch(String userId, String keyword) {
        System.out.println("正在查询商务信息，关键词：" + keyword);
        return "关于【" + keyword + "】的商务信息查询结果";
    }
}
