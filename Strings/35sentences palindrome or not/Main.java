import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        String x = s.nextLine();
        x = x.toLowerCase();
        String c = "";
        for(int i=0; i<x.length(); i++)
        {
            char ch = x.charAt(i);

            if(ch != ' ')
            {
                c= c+ ch;
            }
        }
        String rev = "";
        for(int i=0; i<c.length(); i++)
        {
            rev = c.charAt(i) + rev;
        }
        if(c.equals(rev))
        {
            System.out.print("Palindrome");
        }
        else
        {
            System.out.print("Not Palindrome");
        }
    }
}