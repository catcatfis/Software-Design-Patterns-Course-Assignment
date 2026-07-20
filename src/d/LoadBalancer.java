package d;

import java.util.ArrayList;
import java.util.List;

public class LoadBalancer {
    // 饿汉式单例
    private static final LoadBalancer loadbalancer = new LoadBalancer();
    // 服务器列表
    private List<String> serverList;
    // 请求计数
    private int requestCount = 0;
    private LoadBalancer() {
        serverList = new ArrayList<>();
        serverList.add("Server 1");
        serverList.add("Server 2");
        serverList.add("Server 3");
        serverList.add("Server 4");
        System.out.println("负载均衡器初始化完成...");
        System.out.println("当前服务器集群: " + serverList);
    }

    public static LoadBalancer getloadbalancer() {
        return loadbalancer;
    }

    public void addServer(String server) {
        serverList.add(server);
        System.out.println("添加服务器: " + server);
        System.out.println("当前服务器集群: " + serverList);
    }

    public void removeServer(String server) {
        serverList.remove(server);
        System.out.println("删除服务器: " + server);
        System.out.println("当前服务器集群: " + serverList);
    }
    public List<String> getServer() {
        return new ArrayList<>(serverList);
    }



}