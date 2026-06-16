public class Main {
    public static void main(String[] args) {

        int[] arr = {4, 6, 9, 11, 16};

        int min = arr[0];
        int max = arr[0];

        // Step 1: find min and max
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            if (arr[i] > max) max = arr[i];
        }

        System.out.print("Missing elements: ");

        // Step 2: check numbers between min and max
        for (int i = min; i <= max; i++) {

            boolean found = false;

            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.print(i + " ");
                break;
            }
        }
    }
}