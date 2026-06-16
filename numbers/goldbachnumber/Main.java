import java.util.Scanner;
class Main
{
    static int isprime(int n)
    {
        int c=0;
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                c++;
            }
        }
        if(c==2)
        {
            return n;
        }
        else{
            return 0;
        }
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int c=0;
        int a,b;
        for(int i=1;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(isprime(i)+isprime(j)==n)
                {
                    c++;
                }
            }
        }
        for(int i=1;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                a=isprime(i);
                b=isprime(j);
                if(a+b==n)
                {
                    if(c>1)
                    {
                        System.out.println(a+" "+b);
                    }
                }
            }
        }
        if(c == 0)
        {
            System.out.print("No Pairs Found So not a Goldbach Number");
        }
        else if(c == 1)
        {
            System.out.print("Only one Pair Found So not a Goldbach Number");
        }
        else
        {
            System.out.print("Goldbach Number");
        }
    }
}