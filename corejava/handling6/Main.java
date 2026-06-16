import java.util.*;
class Myexception extends Exception
{
    Myexception(String msg)
    {
        super(msg);
    }
}
class A{
    void ArithmeticExceptionHandler(int a,int b)
    {
        try{
            System.out.println(a/b);
        }
        catch(ArithmeticException e)
        {
            System.out.println(e);
        }
    }
    void NullPointerExceptionHandler(String str)
    {
        try
        {
            System.out.println(str.length());
        }
        catch(NullPointerException e)
        {
            System.out.println(e);
        }
    }
    void NumberFormatExceptionHandler(String str)
    {
        try
        {
            int num=Integer.parseInt(str);
            System.out.println(num);
        }
        catch(NumberFormatException e)
        {
            System.out.println(e);
        }
    }
    void userdefinedexceptionhandler(int val)
    {
        try{
            if(val>0)
            {
                System.out.println(val+" success");
            }
            else
            {
                throw new Myexception("invalid value");
            }
        }
        catch(Myexception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        A a=new A();
        try
        {
           a.ArithmeticExceptionHandler(s.nextInt(),s.nextInt());
           Thread.sleep(1000);
           a.userdefinedexceptionhandler(s.nextInt());
           Thread.sleep(1000);
           a.NumberFormatExceptionHandler(s.next());
           Thread.sleep(1000);
           a.NullPointerExceptionHandler(s.next());
           Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
    }
}