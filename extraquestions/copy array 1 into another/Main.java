import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read size
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        // Read elements
        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Copy array
        int copy[] = new int[n];

        for(int i = 0; i < n; i++) {
            copy[i] = arr[i];
        }

        // Output
        System.out.print("Copied array: ");
        for(int i = 0; i < n; i++) {
            System.out.print(copy[i] + " ");
        }
    }
}