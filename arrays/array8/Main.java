//8.	Find the sum of first and last element in array
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        int sum=0;
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
            
        }
        
            sum=a[0]+a[n-1];
            System.out.print(sum);
        
    }
}