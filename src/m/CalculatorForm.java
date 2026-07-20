package m;

import java.util.Stack;

public class CalculatorForm {
    private AbstractCommand command;
    private final Stack<AbstractCommand> history = new Stack<>();

    public void setCommand(AbstractCommand command) {
        this.command = command;
    }
    public void compute(int value) {
        if (command == null) {
            System.out.println("错误：未设置命令！");
            return;
        }
        command.execute(value);
        history.push(command);
    }

    public void undo() {
        if (history.isEmpty()) {
            System.out.println("没有可撤销的操作！");
            return;
        }
        AbstractCommand lastCommand = history.pop();
        lastCommand.undo();
    }

    // 显示当前结果
    public void showResult() {
        if (command instanceof AddCommand) {
            System.out.println("当前结果：" + ((AddCommand) command).getResult());
        }
    }
}
