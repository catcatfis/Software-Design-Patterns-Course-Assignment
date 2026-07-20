package l;

public class ProxySearcher implements Searcher {
    private RealSearcher searcher = new RealSearcher();
    private AccessValidator validator = new AccessValidator();
    private Logger logger = new Logger();

    @Override
    public String doSearch(String userId, String keyword) {
        if (!validator.validate(userId)) {
            return "访问被拒绝！您不是合法用户，无法使用商务信息查询系统。";
        }
        String result = searcher.doSearch(userId, keyword);
        logger.log(userId, keyword);
        return result;
    }
}
