// Common Resource Class
class SharedResource {

    // Synchronized method → Thread Safe
    synchronized void printNumbers(String threadName) {

        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " : " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Custom Thread Class
class MyThread extends Thread {

    SharedResource resource;

    MyThread(SharedResource resource, String name) {
        super(name);
        this.resource = resource;
    }

    public void run() {
        resource.printNumbers(getName());
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        MyThread t1 = new MyThread(resource, "Thread-1");
        MyThread t2 = new MyThread(resource, "Thread-2");
        MyThread t3 = new MyThread(resource, "Thread-3");
        MyThread t4 = new MyThread(resource, "Thread-4");
        MyThread t5 = new MyThread(resource, "Thread-5");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}