/*Arrayelemts multiplying 
      Input:[1,2,3,4]
     Output:[24,12,8,6]
*/
/*public class Main{
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4};
        int n = arr.length;

        int[] result = new int[n];

        // Step 1: for each element
        for (int i = 0; i < n; i++) {

            int product = 1;

            // Step 2: multiply all except itself
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    product = product * arr[j];
                }
            }

            result[i] = product;
        }

        // Step 3: print result
        System.out.print("Output: ");
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}*/
public class Main {
    public static void main(String[] args) {

        int[] arr = {1,2,3,4};
        int n = arr.length;

        int[] result = new int[n];

        int product = 1;

        // Step 1: calculate cumulative product
        for (int i = 0; i < n; i++) {
            product = product * arr[i];
            result[i] = product;
        }

        // Step 2: print result
        System.out.print("Output: ");
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}