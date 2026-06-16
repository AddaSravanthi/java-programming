//second largest prime from an array
import java.util.Scanner;

class Main {

    public static boolean isPrime(int num) {
        if(num<=1)
        return false;
        else{
            int c=0;
            for(int i=1;i<=num;i++)
            {
                if(num%i==0)
                {
                    c++;
                }
            }
            if(c==2)
            {
                return true;
            }
            else{
                return false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Size cannot be negative");
            return;
        }

        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = Math.abs(sc.nextInt()); 
        }

        int max = Integer.MIN_VALUE, secondMax = max;
        for (int i = 0; i < n; i++) {
            if (isPrime(arr[i])) {
                if (arr[i] > max) {
                    secondMax = max;
                    max = arr[i];
                } else if (arr[i] > secondMax && arr[i] != max) {
                    secondMax = arr[i];
                }
            }
        }

        if (secondMax == Integer.MIN_VALUE) {
            System.out.println("No Prime Elements");
        } else {
            System.out.println(secondMax);
        }
    }
}