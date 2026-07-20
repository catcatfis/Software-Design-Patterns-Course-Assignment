package k;

public class RedChessMan extends ChessMan {
    @Override
    public String getColor() {
        return "red";
    }

    @Override
    public void display(ChessPosition position) {
        System.out.println("红棋子，颜色：" + getColor() + "，位置：" + position);
    }
}
