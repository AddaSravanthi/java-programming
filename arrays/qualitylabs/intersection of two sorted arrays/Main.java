/*intersection of two sorted arrays*/
public class Main {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};

        int i = 0, j = 0;

        System.out.print("Intersection: ");

        // Step 1: compare both arrays
        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                i++; // move arr1
            } 
            else if (arr1[i] > arr2[j]) {
                j++; // move arr2
            } 
            else {
                System.out.print(arr1[i] + " ");
                i++;
                j++;
            }
        }
    }
}