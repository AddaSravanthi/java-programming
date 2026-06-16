/*Create a java application where we have one class it contains an instance variable
and a non-static method and a default constructor having private access then Invoke
those properties under a separate class Test by providing dynamic inputs.*/
import java.util.*;
class A{
   int a;
   private A(int a)
   {
       this.a=a;
   }
   static A m1(int a)
   {
       return new A(a);
   }
   void display()
   {
       System.out.println(a);
   }
}
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        A.m1(s.nextInt()).display();
    }
}