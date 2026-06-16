//bouncy Number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();

        int prev = n%10;
        n = n/10;

        boolean inc=false;
        boolean dec=false;

        while(n>0)
        {
            int curr = n%10;

            if(curr < prev)
                inc = true;

            if(curr > prev)
                dec = true;

            prev = curr;
            n = n/10;
        }

        if(inc==true && dec==true)
            System.out.print("Bouncy Number");
        else
            System.out.print("Not Bouncy Number");
    }
}