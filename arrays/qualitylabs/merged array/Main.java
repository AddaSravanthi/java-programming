public class Main {
    public static void main(String[] args) {

        int[] arr1 = {1, 3, 5};
        int[] arr2 = {2, 4, 6};

        int[] result = new int[arr1.length + arr2.length];

        int i = 0, j = 0, k = 0;

        // Step 1: compare and merge
        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                result[k] = arr1[i];
                i++;
            } else {
                result[k] = arr2[j];
                j++;
            }
            k++;
        }

        // Step 2: copy remaining elements
        while (i < arr1.length) {
            result[k] = arr1[i];
            i++;
            k++;
        }

        while (j < arr2.length) {
            result[k] = arr2[j];
            j++;
            k++;
        }

        // Step 3: print result
        System.out.print("Merged array: ");
        for (int x = 0; x < result.length; x++) {
            System.out.print(result[x] + " ");
        }
    }
}