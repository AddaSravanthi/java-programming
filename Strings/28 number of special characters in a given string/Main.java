/* Write a program to count the number of Special keys in a given String? */
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        int c=0;
        int n=x.length();
        for(int i=0;i<n;i++)
        {
            char ch=x.charAt(i);
            if(!(ch>='0' && ch<='9') && !(ch>='a' && ch<='z') && !(ch>='A' && ch<='Z'))
            {
                c++;
            }
        }
        if(c==0)
        {
            System.out.print("no Special Characters found");
        }
        else{
            System.out.print(c);
        }
    }
}