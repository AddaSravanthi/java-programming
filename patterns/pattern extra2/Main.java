import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();  // rows
        int k = sc.nextInt();  // step

        if (n <= 0) {
            System.out.print("Invalid Input");
            return;
        }

        int num = (n * (n + 1) / 2) * k;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num -= k;
            }
            System.out.println();
        }
    }
}