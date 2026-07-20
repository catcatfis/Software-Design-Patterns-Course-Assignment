package o;

public class ConcreteMediator extends Mediator {
    private Button addButton;
    private Button deleteButton;
    private List list;
    private ComboBox cb;
    private TextBox textBox;
    public void setAddButton(Button addButton) {
        this.addButton = addButton;
        addButton.setMediator(this);
    }

    public void setDeleteButton(Button deleteButton) {
        this.deleteButton = deleteButton;
        deleteButton.setMediator(this);
    }

    public void setList(List list) {
        this.list = list;
        list.setMediator(this);
    }

    public void setComboBox(ComboBox cb) {
        this.cb = cb;
        cb.setMediator(this);
    }

    public void setTextBox(TextBox textBox) {
        this.textBox = textBox;
        textBox.setMediator(this);
    }

    @Override
    public void componentChanged(Component c) {
        if (c == addButton) {
            String name = textBox.getText();
            if (name != null && !name.isEmpty()) {
                System.out.println("  [中介者] 新增客户: " + name);
                list.addItem(name);
                cb.addItem(name);
                textBox.setText("");
            } else {
                System.out.println("  [中介者] 客户名称为空，无法新增！");
            }
        } else if (c == deleteButton) {
            String selected = list.getSelectedItem();
            if (selected != null) {
                System.out.println("  [中介者] 删除客户: " + selected);
                list.removeItem(selected);
                cb.removeItem(selected);
                textBox.setText("");
            } else {
                System.out.println("  [中介者] 列表为空，无法删除！");
            }
        } else if (c == list) {
            String selected = list.getSelectedItem();
            if (selected != null) {
                textBox.setText(selected);
            }
        }
        System.out.println("  --- 当前界面状态 ---");
        list.update();
        cb.update();
        textBox.update();
        System.out.println();
    }
}
