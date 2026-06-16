// first prime number and firt fibonacci number for the given number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int fp=0;
        for(int i=n+1; ;i++)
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
                System.out.print(i+" ");
                break;
            }
        }
        int a=0,b=1;
        while(a<=n)
        {
            int c=a+b;
            a=b;
            b=c;
        }
        System.out.print(a+" ");
    }
}