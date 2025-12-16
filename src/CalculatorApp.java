import static controller.InputHelper.*;
import static controller.OperationManager.designateOperation;

public class CalculatorApp {
    public static void main(String[] args) {
        runCalculator();
    }

    private static void runCalculator() {
        do {
            designateOperation(askOperation());
        } while (askContinueCalculator());
    }
}
