package k;

public class Client {
    public static void main(String[] args) {
        ChessManFactory factory = ChessManFactory.getInstance();
        ChessMan black1 = factory.getChessMan("black");
        ChessMan black2 = factory.getChessMan("black");
        ChessMan red1 = factory.getChessMan("red");
        ChessMan red2 = factory.getChessMan("red");
        System.out.println("黑棋子1和黑棋子2是否共享：" + (black1 == black2));
        System.out.println("红棋子1和红棋子2是否共享：" + (red1 == red2));
        System.out.println();
        black1.display(new ChessPosition(1, 1));
        black2.display(new ChessPosition(3, 5));
        red1.display(new ChessPosition(2, 4));
        red2.display(new ChessPosition(6, 8));
        System.out.println();
        System.out.println("工厂中缓存的棋子类型数量：" + factory.getChessManCount());
    }
}
