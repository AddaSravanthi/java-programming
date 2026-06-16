import java.util.Scanner;

class Main {

    static boolean isFibonacci(int num) {
        int a = 0, b = 1, c = 0;

        while (c < num) {
            c = a + b;
            a = b;
            b = c;
        }

        return (c==num) ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int num = 1; // numbers to check

        for (int i = 1; i <= n; i++) {
            int count = 0;

            while (count < i) {
                if (!isFibonacci(num)) {
                    System.out.print(num + " ");
                    count++;
                }
                num++;
            }
            System.out.println();
        }
    }
}