package o;

import java.util.ArrayList;
public class ComboBox extends Component {
    private ArrayList<String> items = new ArrayList<>();
    public void addItem(String item) {
        if (!items.contains(item)) {
            items.add(item);
        }
    }
    public void removeItem(String item) {
        items.remove(item);
    }
    public String getSelectedItem() {
        if (items.isEmpty()) {
            return null;
        }
        return items.get(0);
    }
    public void display() {
        System.out.println("  组合框:   " + items);
    }

    @Override
    public void update() {
        display();
    }
}
