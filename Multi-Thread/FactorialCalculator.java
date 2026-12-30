import java.util.*;
class InvalidNumberException extends Exception {
    public InvalidNumberException(String message) {
        super(message);
    }
}
public class FactorialCalculator extends Thread {
    public long calculateFactorial(int number)
            throws InvalidNumberException {
        if (number < 0) {
            throw new InvalidNumberException(
                "Factorial cannot be calculated for negative numbers."
            );
        }
        long factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial = factorial * i;
        }
        return factorial;
    }

    @Override public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                long result = calculateFactorial(i);
                synchronized (System.out) {
                    System.out.println(
                        "Factorial Thread: " + i + "! = " + result
                    );
                }
                Thread.sleep(500);
            } catch (InvalidNumberException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
