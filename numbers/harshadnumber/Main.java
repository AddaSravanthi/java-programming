/*harshad number*/
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int t=n;
        int sum=0;
        while(t!=0)
        {
            int r=t%10;
            sum=sum+r;
            t=t/10;
        }
        if(n%sum==0)
        {
            System.out.print(n+"is a harshad number");
        }
        else{
            System.out.print("not");
        }
    }
}