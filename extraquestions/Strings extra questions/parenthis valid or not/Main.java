/*import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String x=sc.next();
        Stack<Character> s=new Stack<>();
        int i;
        for(i=0;i<x.length();i++)
        {
            char ch=x.charAt(i);
            if(ch=='(' || ch=='['|| ch=='{')
            {
                s.push(ch);
            }
            else if(!s.isEmpty()){
                if(ch==')' && s.pop()!='(')
                {
                    break;
                }
                else if(ch==']' && s.pop()!='[')
                {
                    break;
                }
                else if(ch=='}' && s.pop()!='{')
                {
                    break;
                }
                
            }
            else{
                break;
            }
        }
        if(i==x.length() && s.isEmpty())
        {
            System.out.print("valid");
        }
        else{
            System.out.print("not valid");
        }
    }
}*/
import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        while(s.contains("()") || s.contains("[]") || s.contains("{}")){
            s=s.replace("{}","");
            s=s.replace("()","");
            s=s.replace("[]","");
        }
        if(s.length()==0){
            System.out.print("Valid");
        }
        else{
            System.out.print("Not valid");
        }
    }
}