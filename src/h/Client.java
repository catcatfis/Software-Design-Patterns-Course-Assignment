package h;

public class Client {
    public static void main(String[] args) {

        Component window = new Window();
        ScrollBarDecorator windowWithScrollBar = new ScrollBarDecorator(window);
        System.out.println("=== 带滚动条的窗体 ===");
        windowWithScrollBar.display();
        windowWithScrollBar.setScrollBar();

        System.out.println();

        Component textBox = new TextBox();
        BlackBorderDecorator textBoxWithBlackBorder = new BlackBorderDecorator(textBox);
        System.out.println("=== 带黑色边框的文本框 ===");
        textBoxWithBlackBorder.display();
        textBoxWithBlackBorder.setBlackBorder();

        System.out.println();

        Component listBox = new ListBox();
        Component listBoxWithScrollBar = new ScrollBarDecorator(listBox);
        Component listBoxWithScrollBarAndBlackBorder = new BlackBorderDecorator(listBoxWithScrollBar);
        System.out.println("=== 既带滚动条又带黑色边框的列表框 ===");
        listBoxWithScrollBarAndBlackBorder.display();
    }
}
