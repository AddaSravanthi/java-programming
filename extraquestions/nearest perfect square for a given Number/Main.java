// nearest perfect square for a given Number
import java.util.Scanner;

class Main {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        if (n < 0) {
            System.out.println("Invalid Input");
            return;
        }

        int a = (int)Math.sqrt(n);   // floor value
        int lower = a * a;
        int upper = (a + 1) * (a + 1);

        if (n - lower <= upper - n) {
            System.out.println(lower);
        } else {
            System.out.println(upper);
        }
    }
}