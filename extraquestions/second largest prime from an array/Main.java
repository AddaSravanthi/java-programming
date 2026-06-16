// second largset prime from an Array
import java.util.Scanner;
class Main
{
    static boolean isPrime(int n)
    {
        if(n<=1)
            return false;
        else{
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
        if(n<=0)
        {
            System.out.print("Invalid input");
        }
        else{
            int a[]=new int[n];
            for(int i=0;i<n;i++)
            {
                a[i]=s.nextInt();
            }
            int m1=Integer.MIN_VALUE;
            int m2=m1;
            for(int i=0;i<n;i++)
            {
                if(isPrime(a[i]))
                {
                    if(a[i]>m1)
                    {
                        m2=m1;
                        m1=a[i];
                    }
                    if(a[i]>m2 && a[i]<m1)
                    {
                        m2=a[i];
                    }
                }
            }
            if(m2==Integer.MIN_VALUE)
            {
                System.out.print("No prime max numbers");
            }
            else{
                System.out.print(m1+" "+m2);
            }
        }
    }
}