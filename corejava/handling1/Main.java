/*Create a Java application where we have to display even no's 
between 1 to 20 by taking time difference of 2 seconds by using
on thread and display odd numbers between 20 to 40 by taking time
difference of 1 seconds by using another thread without using Anonymous 
class and implements keyword and we get some order in values.*/
/*class EvenThread1 extends Thread {
    public void run() {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println("Thread1: " + i);
                try {
                    Thread.sleep(2000); // 2 seconds
                } catch (Exception e) {
                }
            }
        }
    }
}

class EvenThread2 extends Thread {
    public void run() {
        for (int i = 20; i <= 40; i++) {
            if (i % 2 == 1) {
                System.out.println("Thread2: " + i);
                try {
                    Thread.sleep(1000); // 1 second
                } catch (Exception e) {
                }
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {

        EvenThread1 t1 = new EvenThread1();
        EvenThread2 t2 = new EvenThread2();

        t1.start();
        t2.start();
    }
}*/
class EvenThread1 extends Thread {
    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println("Even Thread: " + i);
            try 
            {
                Thread.sleep(2000);
            } catch (Exception e) {
            }
        }
    }
}

class OddThread2 extends Thread {
    public void run() {
        for (int i = 21; i <= 39; i += 2) {
            System.out.println("Odd Thread: " + i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }
    }
}

public class Main {
    public static void main(String[] args) throws Exception {

        EvenThread1 t1 = new EvenThread1();
        OddThread2 t2 = new OddThread2();

        t1.start();
        t1.join();   // Wait till even thread completes

        t2.start();  // Then start odd thread
    }
}