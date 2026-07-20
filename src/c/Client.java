package c;

public class Client {
    public static void main(String[] args) {
        System.out.println("=== 抽象工厂模式 - 皮肤系统演示 ===\n");
        System.out.println("1. 使用Spring皮肤工厂:");
        SkinFactory springFactory = new Spring_SkinFactory();
        
        Button springButton = springFactory.createButton();
        ComboBox springComboBox = springFactory.createComboBox();
        TextField springTextField = springFactory.createTextField();
        
        System.out.print("Spring Button: ");
        springButton.display();
        System.out.print("Spring ComboBox: ");
        springComboBox.display();
        System.out.print("Spring TextField: ");
        springTextField.display();
        
        System.out.println();

        System.out.println("2. 使用Summer皮肤工厂:");
        SkinFactory summerFactory = new Summer_SkinFactory();
        
        Button summerButton = summerFactory.createButton();
        ComboBox summerComboBox = summerFactory.createComboBox();
        TextField summerTextField = summerFactory.createTextField();
        
        System.out.print("Summer Button: ");
        summerButton.display();
        System.out.print("Summer ComboBox: ");
        summerComboBox.display();
        System.out.print("Summer TextField: ");
        summerTextField.display();
    }
}
