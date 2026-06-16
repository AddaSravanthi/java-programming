public class Main {
    public static void main(String[] args) {

        int[] arr1 = {1, 3, 5};
        int[] arr2 = {2, 4, 6};

        int n1 = arr1.length;
        int n2 = arr2.length;

        int[] result = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        // Step 1: take elements alternately
        while (i < n1 && j < n2) {
            result[k++] = arr1[i++];
            result[k++] = arr2[j++];
        }

        // Step 2: copy remaining elements
        while (i < n1) {
            result[k++] = arr1[i++];
        }

        while (j < n2) {
            result[k++] = arr2[j++];
        }

        // Step 3: print result
        System.out.print("Merged array: ");
        for (int x = 0; x < result.length; x++) {
            System.out.print(result[x] + " ");
        }
    }
}