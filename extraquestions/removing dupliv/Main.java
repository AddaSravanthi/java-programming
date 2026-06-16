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

        System.out.print("Array after removing duplicates: ");

        for(int i = 0; i < n; i++) {
            int j;

            // check previous elements
            for(j = 0; j < i; j++) {
                if(arr[i] == arr[j]) {
                    break;
                }
            }

            // if not found before
            if(i == j) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
/*
import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<5)
        {
            System.out.print("Invalid Array Size");
            return;
        }
        
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        
        for(int i=0;i<n;i++)
        {
            int d=0;
            for(int j=i-1;j>=0;j--)
            {
                if(a[i]==a[j])
                {
                    d++;
                    break;
                }
            }
            if(d==0)
            {
                System.out.print(a[i]+" ");
            }
        }

    }
}*/