/*Create a java application where we have one class it contains 3 methods like
indexException, nullException and dataSort all having parameter as ArrayList<String>, 
here IndexOutOfBoundsException, in  indexException nullException method handle method 
handle NullPointerException and in dataSort method display the List in sorted order
(descending), we have to create 3 custom defined threads and access the methods
one each by passing same list object, allow one by one Thread flow without any interruption.*/
import java.util.*;
class A{
    void indexException(ArrayList<String> list)
    {
        try{
            System.out.println(list.get(10));
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    void nullException(ArrayList<String> list)
    {
        list=null;
        try{
            System.out.print(list.size());
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
    void dataSort(ArrayList<String> list)
    {
        Collections.sort(list,Collections.reverseOrder());
        System.out.println(list);
    }
}
class B extends Thread
{
    A a;
    ArrayList<String> list;
    B(A a,ArrayList<String> list)
    {
        this.a=a;
        this.list=list;
    }
    public void run()
    {
        a.indexException(list);
    }
}
class C extends Thread
{
    A a;
    ArrayList<String> list;
    C(A a,ArrayList<String> list)
    {
        this.a=a;
        this.list=list;
    }
    public void run()
    {
        a.nullException(list);
    }
}
class D extends Thread
{
    A a;
    ArrayList<String> list;
    D(A a,ArrayList<String> list)
    {
        this.a=a;
        this.list=list;
    }
    public void run()
    {
        a.dataSort(list);
    }
}
class Main{
public static void main(String args[])
{
   ArrayList<String> al=new ArrayList();
   al.add("apple");
   al.add("cucumber");
   al.add("banana");
   al.add("custardapple");
   A a=new A();
   B b=new B(a,al);
   C c=new C(a,al);
   D d=new D(a,al);
   try{
       b.start();
       b.join();
       c.start();
       c.join();
       d.start();
       
   }
   catch(InterruptedException e)
   {
       System.out.print(e);
   }
}
}
