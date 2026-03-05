class NumberPrinter extends Thread {
    String threadName;

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " Number: " + i);
        }
        System.out.println(threadName + " finished");
    }
}

public class ThreadExample {
    public static void main(String[] args) {
        NumberPrinter thread1 = new NumberPrinter();
        thread1.threadName = "Thread-1";

        NumberPrinter thread2 = new NumberPrinter();
        thread2.threadName = "Thread-2";

        thread1.start();
        thread2.start();
    }
} 
