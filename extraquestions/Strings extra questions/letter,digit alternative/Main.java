import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String m=s.nextLine();
        int n=m.length();
        String r="";
        String d="";
        for(int i=0;i<n;i++)
        {
            char ch=m.charAt(i);
            if((ch>='A' && ch<='Z') || (ch>='a'&& ch<='z'))
            {
                r+=ch;
            }
            else if(ch>='0' && ch<='9')
            {
                d+=ch;
            }
            else{
                System.out.print("invalid input");
                return;
            }
            
        }
        if(d.length()==0)
        {
            System.out.print("no numeric Characters");
            return;
        }
        int c=0;
        for(int i=0;i<r.length();i++)
        {
            System.out.print(r.charAt(i));
            System.out.print(d.charAt(c));
            c++;
            if(c==d.length())
            {
                c=0;
            }
        }
        
    }
}