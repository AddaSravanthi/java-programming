//neon number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int sq=n*n;
        int sum=0;
        while(sq!=0)
        {
            int r=sq%10;
            sum=sum+r;
            sq=sq/10;
        }
        if(sum==n)
        {
            System.out.print("Neon number");
        }
        else{
            System.out.print("not a Neon number");
        }
    }
}