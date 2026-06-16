/*Create a java application where we need to raise 3 pre-defined exceptions like
NullPointerException without using String), NumberFormatException,
IndexOutOfBoundsException(without using Array) and 1 user-defined exception in 
4 different user-defined Threads, here we need to provide one by one Thread flow
without any interruption.*/
import java.util.*;
class Myexception extends Exception
{
    Myexception(String msg)
    {
        super(msg);
    }
}
class A{
    void m1()
    {
        System.out.print("hi");
    }
}
class B extends Thread
{
    public void run()
    {
        try{
         A o=null;
         o.m1();
        }
        catch(NullPointerException e)
        {
            System.out.println(e);
        }
    }
}
class C extends Thread
{
    public void run()
    {
        try{
         String m="sravs";
         System.out.println(m.charAt(10));
        }
        catch(IndexOutOfBoundsException e)
        {
            System.out.println(e);
        }
    }
}
class D extends Thread
{
    public void run()
    {
        try{
         int num=Integer.parseInt("hii");
        }
        catch(NumberFormatException e)
        {
            System.out.println(e);
        }
    }
}
class E extends Thread
{
    public void run()
    {
        try{
            System.out.print("user-defined");
            throw new Myexception("cvbnm,");
        }
        catch(Myexception e)
        {
            System.out.println(e);
        }
    }
}
class Main{
    public static void main(String args[])
    {
        B b=new B();
        C c=new C();
        D d=new D();
        E f=new E();
        try{
           b.start();
           b.join();
           c.start();
           c.join();
           d.start();
           d.join();
           f.start();
           f.join();
        }
        catch(InterruptedException e)
        {
            System.out.print(e);
        }
    }
}