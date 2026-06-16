/*Create a java application where we have one class, it contains a non-static method 
m1 having a parameter and return value one more non static method m2 having parameter
and return value and we have one more non static m3 having parameter and returns boolean
value then invoke methods in such a way that m3) return value should be returned value of m2
and m2 return value should be returned value of m1 method

Note: Invoke only m3 method under main, remaining by achieving method to method calling*/
import java.util.Scanner;
class Main{
    static Scanner s=new Scanner(System.in);
    static Main m=new Main();
    boolean m1(int a)
    {
        System.out.println(a);
        return s.nextBoolean();
    }
    static boolean m2(int a)
    {
        System.out.println(a);
        return m.m1(s.nextInt());
    }
    boolean m3(int a)
    {
        System.out.println(a);
        return m2(s.nextInt());
    }
    public static void main(String args[])
    {
        System.out.println(m.m3(s.nextInt()));
    }
}