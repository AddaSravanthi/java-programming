//Write a program to count the small letters in  a given String? 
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
            if(ch>='a' && ch<='z')
            {
                System.out.print(ch+" ");
                c++;
            }
        }
        if(c==0)
        {
            System.out.print("no small Characters");
        }
        else{
            System.out.print(c);
        }
    }
}