package controller;

import model.Operation;

public class OutputHelper
{
    public static void printOperationOptions() {
        System.out.println("Lista de opções de operações:");
        for (Operation operation : Operation.values()) System.out.println(operation.getDescription());
    }

    public static void printResultCalculateFromOneNumber(double number, double result, String symbol) {
        System.out.println(symbol + number + " = " + result);
    }

    public static void printResultCalculateFromTwoNumbers(double[] numbers, double result, String operationSymbol) {
        System.out.println(numbers[0] + " " + operationSymbol + " " + numbers[1] + " = " + result);
    }
}
