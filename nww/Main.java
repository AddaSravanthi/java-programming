import java.util.*;
class Main
{
    static Scanner sc=new Scanner(System.in);
    static void max(int a[]){
        int m1=Integer.MIN_VALUE;
        int m2=m1,c=0;
        for(int i=0;i<a.length;i++){
            if(prim(a[i])){
            if(a[i]>m1){
                m2=m1;
                m1=a[i];
                c++;
            }
            else if(a[i]>m2 && a[i]<m1)
            m2=a[i];
            }
        }
        if(m2==Integer.MIN_VALUE)
        System.out.print("No Prime Elements.");
        else
        System.out.print(m2);
        
    }
    static boolean prim(int n){
        if(n<=1)
        return false;
        for(int i=2;i<n/2;i++){
            if(n%i==0)
            return false;
        }
        return true;
    }
    public static void main(String args[])
    {
        //Write your code here.  
        int n=sc.nextInt();
        if(n<=0)
        System.out.print("Size canot be Negative.");
        else{
            int a[]=new int[n];
            for(int i=0;i<n;i++)
            a[i]=Math.abs(sc.nextInt());
            max(a);
        }
    }
}
//leader Elements
import java.util.Scanner;
class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = Math.abs(sc.nextInt());

        if(n == 0)
        {
            System.out.print("Invalid Input");
            return;
        }

        int a[] = new int[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;

        // Traverse from right
        for(int i = n - 1; i >= 0; i--)
        {
            if(a[i] > max)
            {
                max = a[i];
                System.out.print(max + " ");
            }
        }
    }
}