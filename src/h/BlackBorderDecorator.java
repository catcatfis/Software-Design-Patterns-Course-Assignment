package h;

public class BlackBorderDecorator extends ComponentDecorator {
    public BlackBorderDecorator(Component component) {
        super(component);
    }
    @Override
    public void display() {
        super.display();
        System.out.println("Displaying Black Border");
    }
    public void setBlackBorder() {
        System.out.println("Setting Black Border");
    }
}
