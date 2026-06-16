/* Write a program to find the numbers in a given String and print there index values? */
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        int n=x.length();

        int c=0;

        for(int i=0;i<n;i++)
        {
            char ch=x.charAt(i);

            if(ch>='0' && ch<='9')
            {
                System.out.print(i+" ");
                c= 1;
            }
        }

        if(c == 0)
        {
            System.out.print("no numbers found");
        }
    }
}