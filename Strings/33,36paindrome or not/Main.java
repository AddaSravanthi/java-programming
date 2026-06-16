/* Write a program to print the reverse of a given word  and palindrome or not? */
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String m=s.next();
        String x=m.toLowerCase();
        int n=x.length();
        String rev="";
        for(int i=0;i<n;i++)
        {
            char ch=x.charAt(i);
            rev=ch+rev;
        
        }
        System.out.println(rev);
        if(rev.equals(x))
        {
            System.out.print("palindrome Strings");
        }
        else{
            System.out.print("not a palindrome");
        }
    }
}