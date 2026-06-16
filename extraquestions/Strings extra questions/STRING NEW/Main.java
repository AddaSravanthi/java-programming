/*Q. Write a program to find the smallest substring in "s" that contains all characters from "t" (including duplicates).


Constraints:
Input              :           First line input consists of String value i.e. main string.

                                  Second line input consists of String value i.e. target string

Output           :          Print smallest substring that contains all the characters from "t".

Constraints   :          If multiple such substrings exist, return the one that appears earliest in "t" String. If no such substring exists, return "No substring exists".

Note               :          input consists of only capital characters, if any small characters are given then convert them into capital and print the output.


Example:
Input1      :       ADOBECODEBANC
                         ABC
Output1   :       BANC

 

Input2      :       BBAA
                         aba
Output2   :       BAA

 


Explanation:
Input1      :      ADOBECODEBANC

                         ABC

Output1   :       BANC

Explaination :   "ADOBEC" contains A, B, C (length 6)

                          "CODEBA" contains C, O, D, E, B, A (length 6)

                          "BANC" contains B, A, N, C (length 4) ← SHORTEST!

 

Input2      :       BBAA

                         aba

Output2   :       BAA

Explaination : Need one 'a' and one 'b' (with an extra 'a')*/
import java.util.*;

class Main {

    static boolean containsAll(String sub, String t) {

        int[] f1 = new int[256];
        int[] f2 = new int[256];

        for (int i = 0; i < sub.length(); i++) {
            f1[sub.charAt(i)]++;
        }

        for (int i = 0; i < t.length(); i++) {
            f2[t.charAt(i)]++;
        }

        for (int i = 0; i < 256; i++) {
            if (f1[i] < f2[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine().toUpperCase();
        String t = sc.nextLine().toUpperCase();

        String ans = "";
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < s.length(); i++) {

            for (int j = i; j < s.length(); j++) {

                String sub = s.substring(i, j + 1);

                if (containsAll(sub, t)) {

                    if (sub.length() < min) {
                        min = sub.length();
                        ans = sub;
                    }

                    break;
                }
            }
        }

        if (ans.equals("")) {
            System.out.println("No substring exists");
        } else {
            System.out.println(ans);
        }
    }
}