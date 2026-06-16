/*.missing number in an unsorted array*/
public class MissingUnsorted {
    public static void main(String[] args) {

        int[] arr = {3, 1, 4, 5};

        int n = arr.length + 1; // total numbers including missing

        int totalSum = n * (n + 1) / 2;
        int arraySum = 0;

        // Step 1: find sum of array
        for (int i = 0; i < arr.length; i++) {
            arraySum += arr[i];
        }

        // Step 2: missing number
        int missing = totalSum - arraySum;

        System.out.println("Missing number: " + missing);
    }
}