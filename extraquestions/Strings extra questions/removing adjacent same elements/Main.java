//mississippi - m
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine().replace(" ","").toLowerCase();
        String r="";
        int n=x.length();
        for(int i=0;i<n;i++)
        {
            char ch=x.charAt(i);
            if(r.length()>0 && r.charAt(r.length()-1)==ch)
            {
                r=r.substring(0,r.length()-1);
            }
            else{
                r=r+ch;
            }
        }
        if(r.length()==0)
        {
            System.out.print("empty");
        }
        else{
            System.out.print(r);
        }
    }
}