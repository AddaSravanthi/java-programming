/*Create a java application where we have 2 interfaces having one abstract 
and one defined method. An abstract class having one abstract method and a 
constructor having any of the interface object as parameter then provide
functionality for these in a concrete class and invoke them under main of
separate class Test.*/
import java.util.*;
interface one
{
    static Scanner s=new Scanner(System.in);
    int m1(float a);
    static int m2(float a)
    {
        System.out.println(a);
        return s.nextInt();
    }
}
interface two extends one
{
    int m3(float a);
    static int m4(float a)
    {
        System.out.println(a);
        return s.nextInt();
    }
}
abstract class Ab implements two
{
    Ab(one o)
    {
        System.out.println("abstarct class constructor");
    }
}
class Cc extends Ab
{
    Cc(one o)
    {
        super(o);
    }
    public int m1(float a)
    {
        System.out.println(a);
        return s.nextInt();
    }
    public int m3(float a)
    {
        System.out.println(a);
        return s.nextInt();
    }
    
}
class Main
{
    public static void main(String args[])
    {
        Scanner s=one.s;
        Cc c=new Cc(null);
        System.out.println(c.m1(s.nextFloat()));
        System.out.println(one.m2(s.nextFloat()));
        System.out.println(c.m3(s.nextFloat()));
        System.out.println(two.m4(s.nextFloat()));
        
    }
}
