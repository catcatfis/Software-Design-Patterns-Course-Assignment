package m;
public class AddCommand extends AbstractCommand {
    private Adder adder = new Adder();
    private int oldValue; // 执行加法前的值，用于撤销
    private int newValue; // 执行加法后的值
    @Override
    public int execute(int value) {
        oldValue = newValue;
        newValue = adder.add(newValue, value);
        System.out.println("执行加法：" + oldValue + " + " + value + " = " + newValue);
        return newValue;
    }
    @Override
    public int undo() {
        int temp = newValue;
        newValue = oldValue;
        System.out.println("撤销加法：" + temp + " -> " + oldValue);
        return oldValue;
    }
    public int getResult() {
        return newValue;
    }
}
