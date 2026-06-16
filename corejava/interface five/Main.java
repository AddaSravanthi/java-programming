/*4. Create a Java Application where we have two interfaces with respective both
abstract and defined methods each, an Abstract class with parameterized constructor, 
abstract and defined method (it has to act as implementation class of both interfaces). 
Then we have to provide implementation for abstract class into one concrete class, 
we have another concrete class with one user defined method named invoke with parameter 
as abstract class object and return type is implementation class of both interfaces, 
invoke this method under main method of class Test by providing dynamic iNouts.*/
import java.util.*;
interface one
{
    static Scanner s=new Scanner(System.in);
    int m1(int a);
    static int m2(int a)
    {
        System.out.println(a);
        return s.nextInt();
    }
}
interface Two
{
    //static Scanner s=one.s;
    int m3(int a);
    static void m4(int a)
    {
        System.out.println(a);
    }
}
abstract class A implements one,Two
{
    A(int x)
    {
        System.out.println(x);
    }
    abstract int m5(int a);
    void m6(int a)
    {
        System.out.println("hiiii");
        
    }
}
class Concrete extends A
{
    Concrete(int x)
    {
        super(x);
    }
    public int m1(int a)
    {
        System.out.println(a);
        return s.nextInt();
    }
    public int m3(int a)
    {
        System.out.println(a);
        return s.nextInt();
    }
    public int m5(int a)
    {
        System.out.println(a);
        return s.nextInt();
    }
}
class C 
{
    static A invoke(A a)
    {
        return a;
    }
}
class Main{
    public static void main(String args[])
    {
        Scanner s=one.s;
        A a=C.invoke(new Concrete(s.nextInt()));
        System.out.println(a.m1(s.nextInt()));
        System.out.println(one.m2(s.nextInt()));
        System.out.println(a.m3(s.nextInt()));
        Two.m4(s.nextInt());
        System.out.println(a.m5(s.nextInt()));
        a.m6(s.nextInt());
        
    }
}