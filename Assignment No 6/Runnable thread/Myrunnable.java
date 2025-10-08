class MyRunnable1 implements Runnable {
    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println("Thread " + Thread.currentThread().getName() + " is running");
        }
    }

    public static void main(String[] args) {
        MyRunnable1 myRunnable = new MyRunnable1();

        Thread thread1 = new Thread(myRunnable, "IT");
        Thread thread2 = new Thread(myRunnable, "CS");
        Thread thread3 = new Thread(myRunnable, "ECE");

        thread1.start();
        thread2.start();
        thread3.start();
    }
}