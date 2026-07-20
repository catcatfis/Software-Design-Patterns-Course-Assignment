package k;

public class BlackChessMan extends ChessMan {
    @Override
    public String getColor() {
        return "black";
    }

    @Override
    public void display(ChessPosition position) {
        System.out.println("黑棋子，颜色：" + getColor() + "，位置：" + position);
    }
}
