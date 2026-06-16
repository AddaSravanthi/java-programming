//print the numbers in a range whose sum id divisible by given Element
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        int k=s.nextInt();
        for(int i=a;i<=b;i++)
        {
            int t=i;
            int sum=0;
            while(t!=0)
            {
                int r=t%10;
                sum=sum+r;
                t=t/10;
            }
            if(sum%k==0)
            {
                System.out.print(i+" ");
            }
            
        }
    }
}