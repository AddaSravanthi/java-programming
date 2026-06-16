// given number is fib or not if fib prints its positon
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a=0,b=1,d=0;
        while(a<=n)
        {
            if(a==n)
            {
                System.out.print("Given number is fibonacci and it's position is "+d);
                return;
            }
            int c=a+b;
            a=b;
            b=c;
            d++;
        }
        System.out.println("not a fib");
    }
}