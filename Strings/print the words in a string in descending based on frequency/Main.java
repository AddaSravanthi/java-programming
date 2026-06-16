import java.util.*;

class Main {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        String str = s.nextLine();

        String words[] = str.split(" ");
        int n = words.length;

        int count[] = new int[n];

        // Step 1: count frequency
        for (int i = 0; i < n; i++) {

            boolean already = false;
            for (int k = 0; k < i; k++) {
                if (words[i].equals(words[k])) {
                    already = true;
                    break;
                }
            }

            if (already)
                continue;

            int c = 1;

            for (int j = i + 1; j < n; j++) {
                if (words[i].equals(words[j])) {
                    c++;
                }
            }

            count[i] = c;
        }

        // Step 2: Bubble Sort (by count descending)
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (count[j] < count[j + 1]) {

                    // swap counts
                    int temp = count[j];
                    count[j] = count[j + 1];
                    count[j + 1] = temp;

                    // swap words
                    String t = words[j];
                    words[j] = words[j + 1];
                    words[j + 1] = t;
                }
            }
        }

        // Step 3: print only once (avoid duplicates)
        for (int i = 0; i < n; i++) {

            boolean alreadyPrinted = false;
            for (int k = 0; k < i; k++) {
                if (words[i].equals(words[k])) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted && count[i] > 0) {
                System.out.println(words[i] + " " + count[i]);
            }
        }
    }
}