//spy number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int t=n;
        int sum=0,pro=1;
        while(t!=0)
        {
            int r=t%10;
            pro=pro*r;
            sum=sum+r;
            t=t/10;
        }
        if(sum==pro)
        {
            System.out.print("spy number");
        }
        else{
            System.out.print("not a spy number");
        }
    }
}