//strong Number or peterson number or krishnamurthy number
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
            int fact=1;
           int r=t%10;
           for(int i=1;i<=r;i++)
           {
               fact=fact*i;
           }
           sum=sum+fact;
           t=t/10;
        }
        if(sum==n)
        {
            System.out.print("Strong number");
        }
        else{
            System.out.println("not a Strong number");
        }
    }
}