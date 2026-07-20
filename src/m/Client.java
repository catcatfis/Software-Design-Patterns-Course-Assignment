package m;

public class Client {
    public static void main(String[] args) {
        AddCommand addCommand = new AddCommand();
        CalculatorForm calculator = new CalculatorForm();
        calculator.setCommand(addCommand);
        System.out.println("===== 简易计算器（命令模式）=====");
        calculator.compute(5);    // 0 + 5 = 5
        calculator.showResult();
        calculator.compute(10);   // 5 + 10 = 15
        calculator.showResult();
        calculator.compute(8);    // 15 + 8 = 23
        calculator.showResult();
        System.out.println();
        System.out.println("===== 撤销操作 =====");
        calculator.undo();        // 撤销 +8，回到 15
        calculator.showResult();
        calculator.undo();        // 撤销 +10，回到 5
        calculator.showResult();
        calculator.undo();        // 撤销 +5，回到 0
        calculator.showResult();
        System.out.println();
        System.out.println("===== 无操作可撤销 =====");
        calculator.undo();        // 栈已空
    }
}
