 /*Write a program to print most repeated word in a given String?

Input  : First Line of Input consists of a string

Output : Print the Most repeated word in the string

 

 


Constraints:
Note : Ignore the Case


Example:
Input 1 : king is always king is kohli

Output 1 : king

Input 2 :  we are all trainers we are all going to mOvie all ARE SOFTware

Output 2 :  are

Input 3 : Iam going to the movie

Output  : Iam*/
 /*Write a program to print most repeated character and word in a given String?*/
/*import java.util.*;

class Main {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        String str = s.nextLine();

        int max = 0;
        char m = ' ';

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == ' ')
                continue;
            boolean alreadyPrinted = false;
            for (int k = 0; k < i; k++) {
                if (ch == str.charAt(k)) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted)
                continue;

            int count = 1;

            for (int j = i + 1; j < str.length(); j++) {
                if (ch == str.charAt(j)) {
                    count++;
                }
            }

            // ✅ compare AFTER counting
            if (count > max) {
                max = count;
                m = ch;
            }
        }

        System.out.println( m + " " + max);
    }
}*/
import java.util.*;

class Main {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);

        // input string
        String str = s.nextLine();

        // split into words
        String words[] = str.split(" ");

        int max = 0;
        String maxWord = "";

        for (int i = 0; i < words.length; i++) {

            // skip already counted words
            boolean alreadyPrinted = false;
            for (int k = 0; k < i; k++) {
                if (words[i].equals(words[k])) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (alreadyPrinted)
                continue;

            int count = 1;

            // count occurrences
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                }
            }

            // update max
            if (count > max) {
                max = count;
                maxWord = words[i];
            }
        }

        System.out.println("Most repeated word: " + maxWord + " " + max);
    }
}
/*import java.util.*;

class Main {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        String str = s.nextLine();

        // ================= WORD PART =================
        String words[] = str.split(" ");

        int maxWordCount = 0;
        String maxWord = "";

        for (int i = 0; i < words.length; i++) {

            boolean already = false;
            for (int k = 0; k < i; k++) {
                if (words[i].equals(words[k])) {
                    already = true;
                    break;
                }
            }

            if (already)
                continue;

            int count = 1;

            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                }
            }

            if (count > maxWordCount) {
                maxWordCount = count;
                maxWord = words[i];
            }
        }

        // ================= CHARACTER PART =================
        int maxCharCount = 0;
        char maxChar = ' ';

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == ' ')  // ignore spaces
                continue;

            boolean already = false;
            for (int k = 0; k < i; k++) {
                if (str.charAt(k) == ch) {
                    already = true;
                    break;
                }
            }

            if (already)
                continue;

            int count = 1;

            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(j) == ch) {
                    count++;
                }
            }

            if (count > maxCharCount) {
                maxCharCount = count;
                maxChar = ch;
            }
        }

        // ================= OUTPUT =================
        System.out.println("Most repeated word: " + maxWord + " " + maxWordCount);
        System.out.println("Most repeated character: " + maxChar + " " + maxCharCount);
    }
}*/