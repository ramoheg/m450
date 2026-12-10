package com.example.calculator;

public class Calculator {
    private final Calculate calculate;

    public Calculator(Calculate calculate) {
        this.calculate = calculate;
    }

    public int calculate(int a, int b, Operation operation) {
        if (operation == Operation.Add) {
            return calculate.add(a, b);
        }

        if (operation == Operation.Subtract) {
            return calculate.subtract(a, b);
        }

        throw new IllegalArgumentException("Unsupported operation: " + operation);
    }
}
