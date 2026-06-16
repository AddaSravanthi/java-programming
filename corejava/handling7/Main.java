public class Main {

    public static void main(String[] args) {
        
       /* Runnable r1 = ()->  {
            System.out.println("Numbers Thread:");
            for (int i = 1; i <= 10; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
        };*/
        Thread t=new Thread()
        {
            public void run()
            {
            System.out.println("Numbers Thread:");
            for (int i = 1; i <= 10; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
            }
        };
        Runnable r2 = () -> {
            System.out.println("Alphabets Thread:");
            for (char ch = 'A'; ch <= 'J'; ch++) {
                System.out.print(ch + " ");
            }
            System.out.println();
        };

        Thread t2 = new Thread(r2);

        t.start();
        t2.start();
    }
}