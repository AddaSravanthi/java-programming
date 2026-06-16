/* Write a program to find and print max the count of a each and every character in a given String? */

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        a=a.replace(" ","").toLowerCase();
        char n[] = a.toCharArray();

        int max = 0;
        char ch = ' ';

        for (int i = 0; i < n.length; i++) {

            int c = 0;

            for (int j = 0; j < n.length; j++) {
                if (n[i] == n[j]) {
                    c++;
                }
            }

            if (c > max) {
                max = c;
                ch = n[i];
            }
        }

        System.out.println(ch + " " + max);
    }
}