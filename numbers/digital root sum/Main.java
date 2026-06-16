//digital root sum i/p=9+8+7+5=29 2+9=11 1+1=2
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        
        while(n>=10)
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
        System.out.print(n);
    }
}