//largest subarray in the given array whose sum is prime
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
        int max=0,x=0,y=0;
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                int sum=0,c=0;
                for(int k=i;k<=j;k++)
                {
                    sum=sum+a[k];
                    c++;
                }
                if(isprime(sum) && c>max)
                {
                    max=c;
                    x=i;
                    y=j;
                }
            }
        }
        for(int i=x;i<=y;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}