/*  Write a program to convert all small characters into capital characters and all capitals 
characters into small characters of alternative places?*/
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        int n=x.length();

        for(int i=0;i<n;i++)
        {
            char ch=x.charAt(i);

            if(i % 2 == 0)
            {
                if(ch>='a' && ch<='z')
                {
                    ch = (char)(ch - 32);
                }
                else if(ch>='A' && ch<='Z')
                {
                    ch = (char)(ch + 32);
                }
            }

            System.out.print(ch);
        }
    }
}