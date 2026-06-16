/*valid password or not*/
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        int n=x.length();

        int small=0, digit=0, special=0;
        boolean b=false;
        if(n==9)
        {
            for(int i=0;i<n;i++)
            {
                char ch=x.charAt(i);
                if(i==0 && (ch>='A' && ch<='Z'))
                {
                    b=true;
                }
                else if(ch>='a' && ch<='z')
                {
                    small=1;
                }
                else if(ch>='0' && ch<='9')
                {
                    digit=1;
                }
                else
                {
                    special=1;
                }
            }

            if(b==true && small==1 && digit==1 && special==1)
            {
                System.out.print("Valid Password");
            }
            else
            {
                System.out.print("Not a Valid Password");
            }
        }
        else
        {
            System.out.print("Not a Valid Password");
        }
    }
}