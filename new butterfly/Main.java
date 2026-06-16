class Main {

    public static void main(String[] args) {

        int n = 5;

        // TOP PART
        for (int i = 1; i <= n; i++) {

            
            for (int j = 1; j <=i; j++) {
                char ch=(char)(j+64);
                System.out.print(ch);
                /*if (j < i - 1) 
                System.out.print(" ");*/
            }

            // Middle spaces
            int spaces = (n - i) * 4 - 1;
            if (i == n) spaces = 1;

            for (int j = 1; j < =spaces; j++) {
                System.out.print(" ");
            }

            // Right letters
            for (int j = i - 1; j >= 0; j--) {

                if (i == n && j == i - 1) continue;

                System.out.print((char) ('A' + j));
                if (j > 0) System.out.print(" ");
            }

            System.out.println();
        }

        // BOTTOM PART
        for (int i = n - 1; i >= 1; i--) {

            // Left letters
            for (int j = 0; j < i; j++) {
                System.out.print((char) ('A' + j));
                if (j < i - 1) System.out.print(" ");
            }

            // Middle spaces
            int spaces = (n - i) * 4 - 1;

            for (int j = 0; j < spaces; j++) {
                System.out.print(" ");
            }

            // Right letters
            for (int j = i - 1; j >= 0; j--) {
                System.out.print((char) ('A' + j));
                if (j > 0) System.out.print(" ");
            }

            System.out.println();
        }
    }
}