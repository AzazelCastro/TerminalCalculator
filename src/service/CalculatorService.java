package service;

public class CalculatorService {

    public static double calculateSquareRoot(double number) {
        if (number < 0) throw new ArithmeticException("Não é possível calcular raiz quadrada de número negativo!");
        return Math.sqrt(number);
    }

    public static double calculateAdditionFromTwoNumbers(double[] numbers) {
        return numbers[0] + numbers[1];
    }

    public static double calculateSubtractionFromTwoNumbers(double[] numbers) {
        return numbers[0] - numbers[1];
    }

    public static double calculateDivisionFromTwoNumbers(double[] numbers) {
        if (numbers[1] == 0) throw new ArithmeticException("Divisão por zero não é permitida!");
        return numbers[0] / numbers[1];
    }

    public static double calculateMultiplicationFromTwoNumbers(double[] numbers) {
        return numbers[0] * numbers[1];
    }

    public static double calculateExponentiationFromTwoNumbers(double[] numbers) {
        return Math.pow(numbers[0], numbers[1]);
    }

}
