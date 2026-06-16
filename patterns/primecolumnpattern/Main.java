import java.util.Scanner;
class Main
{
    static int isprime(int n)
    {
        int c=0;
        for(int i=2; ;i++)
        {
            int fc=0;
            for(int j=1;j<=i;j++)
            {
                if(i%j==0)
                {
                    fc++;
                }
            }
            if(fc==2)
            {
                c++;
            }
            if(c==n)
            {
                return i;
            }
        }
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            int a=i;
            for(int j=1;j<=i;j++)
            {
                System.out.print(isprime(a)+" ");
                a=a+(n-j);
            }
            System.out.println();
        }
    }
}