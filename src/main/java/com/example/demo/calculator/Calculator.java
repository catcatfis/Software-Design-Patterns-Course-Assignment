package com.example.demo.calculator;

import com.example.demo.logsystem.core.LogManager;
import com.example.demo.logsystem.core.Logger;
import com.example.demo.logsystem.core.MDC;

import java.util.Scanner;
import java.util.UUID;

public class Calculator {

    private final Logger logger;

    public Calculator() {
        this.logger = LogManager.getInstance().getLogger("Calculator");
    }

    public void start() {
        logger.info("========== Calculator started ==========");
        MDC.put("operationId", UUID.randomUUID().toString().substring(0, 8));
        Scanner scanner = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("  欢迎使用四则运算计算器");
        System.out.println("  输入格式: 数字 运算符 数字 (例如: 14 * 8)");
        System.out.println("  输入 exit 退出程序");
        System.out.println("========================================");
        while (true) {
            System.out.print("\n请输入表达式: ");
            String input = scanner.nextLine().trim();
            if ("exit".equalsIgnoreCase(input)) {
                logger.info("User requested exit");
                break;
            }
            if (input.isEmpty()) {
                continue;
            }
            MDC.put("traceId", UUID.randomUUID().toString().substring(0, 8));
            processInput(input);
        }

        scanner.close();
        logger.info("========== Calculator stopped ==========");
        MDC.clear();
    }

    private void processInput(String input) {
        long startTime = System.currentTimeMillis();
        logger.info("User input: " + input);
        logger.debug("Parsing expression: " + input);

        try {
            // 解析表达式
            String[] parts = parseExpression(input);
            double num1 = Double.parseDouble(parts[0]);
            String operator = parts[1];
            double num2 = Double.parseDouble(parts[2]);

            logger.debug("Parsed: num1=" + num1 + ", operator=" + operator + ", num2=" + num2);
            logger.trace("enter calculate method");

            // 执行计算
            double result = calculate(num1, operator, num2);

            long costTime = System.currentTimeMillis() - startTime;
            String resultMsg = String.format("Expression: %s %s %s = %.4f", num1, operator, num2, result);

            logger.infoWithCostTime(resultMsg, costTime);
            logger.trace("exit calculate method");

            System.out.println("结果: " + result);

        } catch (ArithmeticException e) {
            long costTime = System.currentTimeMillis() - startTime;
            logger.error("Division by zero: " + input, e);
            System.out.println("错误: 除数不能为0");

        } catch (NumberFormatException e) {
            logger.warn("Invalid input format: " + input);
            System.out.println("错误: 输入格式不正确，请输入 '数字 运算符 数字'");

        } catch (IllegalArgumentException e) {
            logger.warn("Invalid expression: " + e.getMessage());
            System.out.println("错误: " + e.getMessage());
        }
    }

    private String[] parseExpression(String input) {
        String[] parts = input.trim().split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("表达式格式错误，需要: 数字 运算符 数字");
        }

        // 验证运算符
        String operator = parts[1];
        if (!operator.equals("+") && !operator.equals("-") &&
            !operator.equals("*") && !operator.equals("/")) {
            throw new IllegalArgumentException("不支持的运算符: " + operator + " (支持: + - * /)");
        }

        // 验证数字
        try {
            Double.parseDouble(parts[0]);
            Double.parseDouble(parts[2]);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("包含无效数字: " + input);
        }

        return parts;
    }

    private double calculate(double num1, String operator, double num2) {
        return switch (operator) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            case "/" -> {
                if (num2 == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                yield num1 / num2;
            }
            default -> throw new IllegalArgumentException("Unknown operator: " + operator);
        };
    }
}
