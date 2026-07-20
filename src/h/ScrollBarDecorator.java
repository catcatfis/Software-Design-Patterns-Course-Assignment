package h;

public class ScrollBarDecorator extends ComponentDecorator {
    public ScrollBarDecorator(Component component) {
        super(component);
    }
    @Override
    public void display() {
        super.display();
        System.out.println("Displaying ScrollBar");
    }
    public void setScrollBar() {
        System.out.println("Setting ScrollBar");
    }
}
