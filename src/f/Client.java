package f;

public class Client {
    public static void main(String[] args) {
        CarController toyCar = new PoliceCarAdapter();
        System.out.println("=== 玩具警车控制演示 ===");
        toyCar.move();
        toyCar.phonate();
        toyCar.twinkle();
        System.out.println("========================");
    }
}
