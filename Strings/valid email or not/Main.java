import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String e=s.next();
        int n=e.length();
        if(n<15 || n>25)
        {
            System.out.print("Invalid");
            return;
        }
        int at=e.indexOf("@");
        int dot=e.lastIndexOf(".");
        if(at==-1 || dot==-1)
        {
            System.out.print("Invalid");
            return;
        }
        if(!Character.isLetter(e.charAt(0)))
        {
            System.out.print("Invalid");
            return;
        }
        String id=e.substring(0,at);
        String domain=e.substring(at+1,dot);
        String ext=e.substring(dot+1);
        for(char ch:id.toCharArray())
        {
            if(!((ch>='A' && ch<='Z') || (ch>='a' && ch<='z') ||(ch>='0' && ch<='9') || ch=='.'|| ch=='_'))
            {
                System.out.print("Invalid");
                return;
            }
        }
        for(char ch:domain.toCharArray())
        {
            if(!((ch>='A' && ch<='Z') || (ch>='a' && ch<='z') ||(ch>='0' && ch<='9')))
            {
                System.out.print("invalid");
                return;
            }
        }
        for(char ch:ext.toCharArray())
        {
            if(!((ch>='A' && ch<='Z') || (ch>='a' && ch<='z')))
            {
                System.out.print("invalid");
                return;
            }
        }
        System.out.print("valid");
    }
}