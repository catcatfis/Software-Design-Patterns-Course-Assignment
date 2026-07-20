package o;

public class Client {
    public static void main(String[] args) {
        ConcreteMediator mediator = new ConcreteMediator();
        Button addButton = new Button("Add");
        Button deleteButton = new Button("Delete");
        List list = new List();
        ComboBox cb = new ComboBox();
        TextBox textBox = new TextBox();
        mediator.setAddButton(addButton);
        mediator.setDeleteButton(deleteButton);
        mediator.setList(list);
        mediator.setComboBox(cb);
        mediator.setTextBox(textBox);
        System.out.println("新增客户「张三」");
        textBox.setText("张三");
        addButton.click();
        System.out.println("新增客户「李四」");
        textBox.setText("李四");
        addButton.click();
        System.out.println("新增客户「王五」");
        textBox.setText("王五");
        addButton.click();
        System.out.println("场景4：新增空名称客户 ");
        addButton.click();
        System.out.println("删除客户");
        deleteButton.click();
        System.out.println("再次删除客户");
        deleteButton.click();
        System.out.println("删除最后一个客户");
        deleteButton.click();
        System.out.println("列表为空时尝试删除");
        deleteButton.click();
    }
}
