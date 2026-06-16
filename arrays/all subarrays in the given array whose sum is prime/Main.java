//all subarrays in the given array whose sum is prime
import java.util.Scanner;
class Main
{
    static boolean isprime(int n)
    {
        if(n<=1)
            return false;
        else
        {
            int fc=0;
            for(int i=1;i<=n;i++)
            {
                if(n%i==0)
                {
                    fc++;
                }
            }
            if(fc==2)
            {
                return true;
            }
            else{
                return false;
            }
        }
        
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                int sum=0;
                for(int k=i;k<=j;k++)
                {
                    sum=sum+a[k];
                }
                if(isprime(sum))
                {
                    for(int k=i;k<=j;k++)
                     {
                         System.out.print(a[k]+" ");
                     }
                     System.out.println();
                }
            }
        }
        
    }
}