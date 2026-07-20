package o;

public class TextBox extends Component {
    private String text = "";

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void display() {
        System.out.println("  文本框:   客户名称 = \"" + text + "\"");
    }

    @Override
    public void update() {
        display();
    }
}
