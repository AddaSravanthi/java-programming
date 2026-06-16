import java.util.*;
class Main
{
    public static void main(String args[])
    {
        String a[]={"10","5","20","+","-","8","*","10","%"};
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<a.length;i++)
        {
            try{
                s.push(Integer.parseInt(a[i]));
            }
            catch(NumberFormatException e)
            {
                if(s.size()>1)
                {
                    int n1=s.pop();
                    int n2=s.pop();
                    if(a[i].equals("+"))
                    {
                        s.push(n2+n1);
                    }
                    else if(a[i].equals("-"))
                    {
                        s.push(n2-n1);
                    }
                    else if(a[i].equals("*"))
                    {
                        s.push(n2*n1);
                    }
                    else if(a[i].equals("/"))
                    {
                        s.push(n2/n1);
                    }
                    else if(a[i].equals("%"))
                    {
                        s.push(n2%n1);
                    }
                }
            }
        }
        System.out.print(s.pop());
    }
}