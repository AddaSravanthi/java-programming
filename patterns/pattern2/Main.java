public class Main {
    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {

            int value = i * (i - 1) / 2 + 1;

            for (int j = 1; j <= n; j++) {
                System.out.print(value++ + " ");
                value += (i + j - 1);
            }

            System.out.println();
        }
    }
}