public class Multithread1 implements Runnable {

    public void run() {
        System.out.println("Thread " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        Multithread1 m = new Multithread1();

        Thread t1 = new Thread(m, "IT-1");
        Thread t2 = new Thread(m, "IT-2");
        Thread t3 = new Thread(m, "IT-3");

        t1.start();
        t2.start();
        t3.start();
    }
}
