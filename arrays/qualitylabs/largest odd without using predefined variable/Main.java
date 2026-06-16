public class Main {
    public static void main(String[] args) {

        int[] arr = {4, 7, 2, 9, 10, 5};

        int largest = 0;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                largest = arr[i];
                found = true;
                break;
            }
        }
        if (found) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] % 2 != 0 && arr[i] > largest) {
                    largest = arr[i];
                }
            }

            System.out.println("Largest odd number: " + largest);
        } else {
            System.out.println("No odd number found");
        }
    }
}