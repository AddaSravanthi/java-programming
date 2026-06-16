//magic Number
//happy Number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();

        while(n>9)
        {
            int sum=0;
            while(n>0)
            {
                int r=n%10;
                sum=sum+r;
                n=n/10;
            }
            n=sum;
        }

        if(n==1)
        System.out.print("magic Number");
        else
        System.out.print("Not magic Number");
    }
}