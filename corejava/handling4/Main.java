// User Defined Exception
class MyException extends Exception {
    MyException(String msg) {
        super(msg);
    }
}

// Thread 1 → Handles Predefined Exception
class Thread1 extends Thread {

    @Override
    public void run() {
        try {
            System.out.println("Thread1 Started");

            // Predefined Exception
            int x = 10 / 0;   // ArithmeticException

        } catch (ArithmeticException e) {
            System.out.println("Thread1 Exception: " + e);
        }
    }
}

// Thread 2 → Handles User Defined Exception
class Thread2 extends Thread {

    @Override
    public void run() {
        try {
            System.out.println("Thread2 Started");

            // Raising User Defined Exception
            throw new MyException("User Defined Exception Occurred");

        } catch (MyException e) {
            System.out.println("Thread2 Exception: " + e.getMessage());
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();

        t1.start();
        t2.start();
    }
}