//smith Number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int temp=n;
        int sum1=0;
        while(temp>0)
        {
            int r=temp%10;
            sum1=sum1+r;
            temp=temp/10;
        }

        int sum2=0;

        for(int i=2;i<=n;i++)
        {
            while(n%i==0)
            {
                int t=i;
                while(t>0)
                {
                    sum2=sum2+(t%10);
                    t=t/10;
                }
                n=n/i;
            }
        }

        if(sum1==sum2)
            System.out.print("Smith Number");
        else
            System.out.print("Not Smith Number");
    }
}