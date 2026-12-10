class CounterThread extends Thread {

    CounterThread(String name) {
        super(name); // set the thread's name
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(getName() + " - step " + i);
            try {
                Thread.sleep(200); // makes the interleaving of threads visible
            } catch (InterruptedException e) {
                System.out.println(getName() + " was interrupted.");
                return;
            }
        }
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        CounterThread t1 = new CounterThread("Thread-1");
        CounterThread t2 = new CounterThread("Thread-2");

        t1.start(); // start() calls run() in a new thread
        t2.start();

        try {
            t1.join(); // wait until both threads finish
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Both threads finished.");
    }
}
