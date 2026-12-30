import java.util.*;
public class NumberPrinter extends Thread {
    @Override public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                synchronized (System.out) {
                    System.out.println("Number Thread: " + i);
                }
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Number printing thread interrupted!");
            Thread.currentThread().interrupt();
        }
    }
}
