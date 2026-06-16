/*Write a program to print the all small characters, then print the capitals character, then print 
the Special characters and print the numbers in a given String? */
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        String x = s.nextLine();
        for(int i=0;i<x.length();i++)
        {
            char ch = x.charAt(i);
            if(ch>='a' && ch<='z')
            {
                System.out.print(ch);
            }
        }
        for(int i=0;i<x.length();i++)
        {
            char ch = x.charAt(i);
            if(ch>='A' && ch<='Z')
            {
                System.out.print(ch);
            }
        }
        for(int i=0;i<x.length();i++)
        {
            char ch = x.charAt(i);
            if(!(ch>='a' && ch<='z') && !(ch>='A' && ch<='Z') && !(ch>='0' && ch<='9'))
            {
                System.out.print(ch);
            }
        }
        for(int i=0;i<x.length();i++)
        {
            char ch = x.charAt(i);
            if(ch>='0' && ch<='9')
            {
                System.out.print(ch);
            }
        }
    }
}