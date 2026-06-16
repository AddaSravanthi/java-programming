//programming,kilogram o/p:ogram
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String s1=s.nextLine();
        String s2=s.nextLine();
        String r="";
        for(int i=0;i<s1.length();i++)
        {
            for(int j=i;j<s1.length();j++)
            {
                String sub=s1.substring(i,j+1);
                if(sub.length()>=2 && s2.contains(sub))
                {
                    if(sub.length() >r.length())
                    {
                        r=sub;
                    }
                }
            }
        }
        System.out.print(r);
    }
}