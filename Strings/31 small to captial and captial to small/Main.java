/* Write a program to convert all small characters into capital characters and all capitals 
characters into small characters remaining characters don’t disturb any thing print Directly?*/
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
            if(ch>='a' && ch<='z')
            {
                ch = (char)(ch - 32);
            }
            else if(ch>='A' && ch<='Z')
            {
                ch = (char)(ch + 32);
            }

            System.out.print(ch);
        }
    }
}