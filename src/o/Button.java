package o;

public class Button extends Component {
    private String name;
    public Button(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void click() {
        System.out.println(">>> 点击了【" + name + "】按钮");
        changed();
    }

    @Override
    public void update() {
    }
}
