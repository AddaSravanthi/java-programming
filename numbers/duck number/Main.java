//duck Number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();

        int t=n;
        boolean b=false;

        if(n==0)
        {
            System.out.print("Not a Duck Number");
            return;
        }

        while(n!=0)
        {
            int r=n%10;

            if(r==0 && n!=t)   
            {
                b=true;
                break;
            }

            n=n/10;
        }

        if(b==true)
        {
            System.out.print(t+" is a Duck Number");
        }
        else
        {
            System.out.print("Not a Duck Number");
        }
    }
}