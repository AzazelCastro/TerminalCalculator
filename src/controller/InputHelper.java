package controller;

import model.Operation;

import java.util.InputMismatchException;
import java.util.Scanner;

import static controller.OutputHelper.*;

public class InputHelper {
    static Scanner scanner = new Scanner(System.in);

    public static double askDouble(String message) {
        double number = 0;
        boolean numberValid = false;

        while (!numberValid) {
            try {
                System.out.print(message);
                number = scanner.nextDouble();
                scanner.nextLine();
                numberValid = true;
            }
            catch (InputMismatchException exception) {
                scanner.nextLine();
                System.out.println("A entrada deve ser um número!");
            }
        }

        return number;
    }

    public static double[] askTwoDouble() {
        return new double[]{
            askDouble("Digite o primeiro número: "),
            askDouble("Digite o segundo número: ")
        };
    }

    public static int askInt(String message) {
        int number = 0;
        boolean numberValid = false;

        while (!numberValid) {
            try {
                System.out.print(message);
                number = scanner.nextInt();
                scanner.nextLine();
                numberValid = true;
            }
            catch (InputMismatchException exception) {
                scanner.nextLine();
                System.out.println("A entrada deve ser um número inteiro!");
            }
        }

        return number;
    }

    public static Operation askOperation() {
        int operation = 0;
        boolean operationValid = false;

        while (!operationValid) {
            try {
                printOperationOptions();
                operation = askInt("Digite a opção:");

                Operation.getOperationFromId(operation);
                operationValid = true;
            }
            catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }

        return Operation.getOperationFromId(operation);
    }

    public static boolean askContinueCalculator() {
        System.out.print("Deseja continuar? (S/n) ");
        String input = scanner.nextLine().trim().toLowerCase();
        return !input.startsWith("n");
    }
}