import java.util.*;
class InvalidThreadExecutionException extends Exception {
    public InvalidThreadExecutionException(String message) {
        super(message);
    }
}
public class Main {
    public static void startThread(Thread thread)
            throws InvalidThreadExecutionException {

        if (thread.getState() != Thread.State.NEW) {
            throw new InvalidThreadExecutionException(
                "Thread has already been started!"
            );
        }
        thread.start();
    }
    public static void main(String[] args) {
        NumberPrinter numberThread = new NumberPrinter();
        FactorialCalculator factorialThread =
                new FactorialCalculator();
        try {
            startThread(numberThread);
            startThread(factorialThread);
            numberThread.join();
            factorialThread.join();

            System.out.println("\nBoth threads completed successfully!");

        } catch (InvalidThreadExecutionException e) {
            System.out.println("Thread Error: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted!");
            Thread.currentThread().interrupt();
        }
    }
}
