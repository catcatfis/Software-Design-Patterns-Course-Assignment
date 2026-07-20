package d;
public class Client {
    public static void main(String[] args) {
        System.out.println("========== 测试单例模式的唯一性 ==========");
        LoadBalancer balancer1 = LoadBalancer.getloadbalancer();
        System.out.println("实例1哈希码: " + balancer1.hashCode());
        LoadBalancer balancer2 = LoadBalancer.getloadbalancer();
        System.out.println("实例2哈希码: " + balancer2.hashCode());
        if (balancer1 == balancer2) {
            System.out.println("✓ 验证成功: balancer1 和 balancer2 是同一个实例!\n");
        } else {
            System.out.println("✗ 验证失败: balancer1 和 balancer2 不是同一个实例!\n");
        }
        System.out.println("========== 测试请求分发功能 ==========");
        for (int i = 1; i <= 5; i++) {
            System.out.print("请求 " + i + ": ");
        }
        System.out.println("\n========== 测试动态添加服务器 ==========");
        balancer1.addServer("Server 5");
        balancer1.addServer("Server 6");
        System.out.println("\n========== 继续测试请求分发(添加服务器后) ==========");
        for (int i = 6; i <= 10; i++) {
            System.out.print("请求 " + i + ": ");
        }
        System.out.println("\n========== 测试删除服务器 ==========");
        balancer1.removeServer("Server 3");
        System.out.println("\n========== 继续测试请求分发(删除服务器后) ==========");
        for (int i = 11; i <= 14; i++) {
            System.out.print("请求 " + i + ": ");
        }

        System.out.println("\n========== 最终服务器列表 ==========");
        System.out.println(balancer1.getServer());
    }
}