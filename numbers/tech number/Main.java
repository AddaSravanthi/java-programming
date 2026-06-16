//tech Number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int t=n;
        int c=0;
        while(t!=0)
        {
            c++;
            t=t/10;
        }
        t=n;
        if(c%2==0)
        {
            int div=1;
            for(int i=1;i<=c/2;i++)
            {
                div=div*10;
            }
            int k=t%div+t/div;
            if(k*k==n)
            {
                System.out.print(n+" tech number");
            }
            else{
                System.out.print("not a tech number");
            }
        }
        
    }
}