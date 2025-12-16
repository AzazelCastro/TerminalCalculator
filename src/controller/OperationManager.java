package controller;

import model.OperandCount;
import model.Operation;

import static controller.InputHelper.askDouble;
import static controller.InputHelper.askTwoDouble;
import static controller.OutputHelper.printResultCalculateFromOneNumber;
import static controller.OutputHelper.printResultCalculateFromTwoNumbers;

public class OperationManager {

    public static void designateOperation(Operation operation) {
        switch (operation.getOperandCount()) {
            case OperandCount.ONE -> processOneNumberOperation(operation);
            case OperandCount.TWO -> processTwoNumberOperation(operation);
        }
    }

    protected static void processTwoNumberOperation(Operation operation) {
        double[] numbers = askTwoDouble();
        try {
            double result = operation.getCalculator().apply(numbers);
            printResultCalculateFromTwoNumbers(numbers, result, operation.getSymbol());
        } catch (ArithmeticException exception) {
            System.out.println(exception.getMessage());
        }
    }

    protected static void processOneNumberOperation(Operation operation) {
        double number = askDouble("Digite um número: ");
        try {
            double result = operation.getCalculator().apply(number);
            printResultCalculateFromOneNumber(number, result, operation.getSymbol());
        } catch (ArithmeticException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
