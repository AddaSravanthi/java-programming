import java.util.*;
class A implements Runnable
{
    static Scanner s=new Scanner(System.in);
    static boolean b=false;
    public void run()
    {
        
        try{
            int n=s.nextInt();
            int c=10/n;
            System.out.println(c);
        }
        catch(ArithmeticException e)
        {
            b=true;
            System.out.println(e);
        }
    }
}
class B implements Runnable
{
    static Scanner s=A.s;
    public void run()
    {
        try{
            if(A.b==true)
            {
                System.out.println("B terminates because A has exception");
                return;
            }
            else{
                int a=Integer.parseInt(s.next());
                System.out.println(a);
                
            }
        }
        catch(NumberFormatException e)
        {
            System.out.println(e);
        }
    }
}
class Main
{
    public static void main(String args[]) throws InterruptedException
    {
        A a=new A();
        B c=new B();
        Thread t1=new Thread(a);
        Thread t2=new Thread(c);
        t1.start();
        t1.join();
        if(A.b==false)
        {
            t2.start();
        }
        else{
            System.out.println("B terminates because A terminates");
        }
    }
}