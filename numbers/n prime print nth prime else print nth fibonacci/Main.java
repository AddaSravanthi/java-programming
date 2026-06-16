// if the given number is prime print nth prime else print nth fibonacci
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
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
            System.out.println(n+"is prime");
            int c=0;
            for(int i=1; ;i++)
            {
                int d=0;
                for(int j=1;j<=i;j++)
                {
                    if(i%j==0)
                    {
                        d++;
                    }
                }
                if(d==2)
                {
                    c++;
                }
                if(c==n)
                {
                    System.out.println(i+" ");
                    break;
                }
                
            }
        }
        else{
            int a=0,b=1;
            for(int i=1;i<n;i++)
            {
                int c=a+b;
                a=b;
                b=c;
            }
            System.out.print(a);
        }
    }
}