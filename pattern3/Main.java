import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String str = sc.nextLine();

        int n = str.length();

        // Upper half (including full line)
        for (int i = n; i >= 1; i--) {

            // Left
            System.out.print(str.substring(0, i));

            // Spaces
            int spaces = 2 * (n - i) + 1;
            for (int s = 0; s < spaces; s++)
                System.out.print(" ");

            // Right
            System.out.print(new StringBuilder(str.substring(0, i)).reverse());

            System.out.println();
        }

        // Lower half
        for (int i = 2; i <= n; i++) {

            System.out.print(str.substring(0, i));

            int spaces = 2 * (n - i) + 1;
            for (int s = 0; s < spaces; s++)
                System.out.print(" ");

            System.out.print(new StringBuilder(str.substring(0, i)).reverse());

            System.out.println();
        }

        sc.close();
    }
}