public class Multithead implements Runnable {
    public void run() {
        for (int i = 0; i < 3; i++)
            System.out.println("Thread " + i + " is running");
    }

    public static void main(String[] args) {
        Multithead myRunnable = new Multithead();
        Thread thread1 = new Thread(myRunnable);
        Thread thread2 = new Thread(myRunnable);
        Thread thread3 = new Thread(myRunnable);

        thread1.start();
        thread2.start();

        thread3.start();

    }
}