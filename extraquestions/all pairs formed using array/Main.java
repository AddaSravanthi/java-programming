//all pairs formed using array
import java.util.Scanner;

class Main {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        if (n <= 0) {
            System.out.print("Invalid Input");
            return;
        }

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = s.nextInt();
        }

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (a[i] == -1) continue; // already used

            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) {
                    System.out.println(a[i] + " " + a[j] + " ");
                    a[j] = -1;
                    // mark as used
                    found = true;
                    break; // move to next i (only one pair at a time)
                }
            }
        }

        if (!found) {
            System.out.print("No Pairs Available");
        }
    }
}