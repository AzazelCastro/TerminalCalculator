package model;

import service.CalculatorService;

import java.util.function.Function;

public enum Operation {
    ADDITION(0, "Soma", "+", OperandCount.TWO, numbers -> CalculatorService.calculateAdditionFromTwoNumbers((double[]) numbers)),
    SUBTRACTION(1, "Subtração", "-", OperandCount.TWO, numbers -> CalculatorService.calculateSubtractionFromTwoNumbers((double[]) numbers)),
    DIVISION(2, "Divisão", "/", OperandCount.TWO, numbers -> CalculatorService.calculateDivisionFromTwoNumbers((double[]) numbers)),
    MULTIPLICATION(3, "Multiplicação", "*", OperandCount.TWO, numbers -> CalculatorService.calculateMultiplicationFromTwoNumbers((double[]) numbers)),
    EXPONENTIATION(4, "Exponenciação", "^", OperandCount.TWO, numbers -> CalculatorService.calculateExponentiationFromTwoNumbers((double[]) numbers)),
    SQUARE_ROOT(5, "Raiz Quadrada", "√", OperandCount.ONE, number -> CalculatorService.calculateSquareRoot((double) number));

    private final int id;
    private final String description;
    private final String symbol;
    private final OperandCount operandCount;
    private final Function<Object, Double> calculator;

    Operation(int id, String description, String symbol, OperandCount operandCount, Function<Object, Double> calculator) {
        this.id = id;
        this.description = id + " - " + description;
        this.symbol = symbol;
        this.operandCount = operandCount;
        this.calculator = calculator;
    }

    public String getDescription() {
        return this.description;
    }

    public String getSymbol() {
        return symbol;
    }

    public Function<Object, Double> getCalculator() {
        return calculator;
    }

    public OperandCount getOperandCount(){
        return operandCount;
    }

    public static Operation getOperationFromId(int id) {
        for (Operation operation : values()) if (operation.id == id) return operation;

        throw new IllegalArgumentException("Opção inválida!");
    }
}