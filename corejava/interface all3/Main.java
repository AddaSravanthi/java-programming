/*Create a jave application where we have one interface it contains two abstract methods
and one defined method having respective parameters and return types.
Inside this interface we have two interfaces having 1 abstract method each.
Take a separate class tike Test and provide implementations for all the templates 
using 3 different ways and invoke all the properties under main method of Test class.*/
import java.util.Scanner;
interface one
{
    static Scanner s=new Scanner(System.in);
    int m1(float a);
    int m2(int b);
    static float m3(boolean a)
    {
        System.out.println(a);
        return s.nextFloat();
    }
    interface two
    {
        String m5(float a);
    }
    interface three
    {
        void m6(float a);
    }
}
class Main implements one
{
   public int m1(float a)
    {
        System.out.println(a);
        return s.nextInt();
    }
    public int m2(int b)
    {
        System.out.println(b);
        return s.nextInt();
    }
    public String m5(float a)
    {
        System.out.println(a);
        return s.next();
    }
    public void m6(float a)
    {
        System.out.println(a);
    }
    public static void main(String args[])
    {
        Scanner s=one.s;
        Main t=new Main();
        System.out.println(t.m1(s.nextFloat()));
        System.out.println(t.m2(s.nextInt()));
        System.out.println(one.m3(s.nextBoolean()));
        System.out.println(t.m5(s.nextFloat()));
        t.m6(s.nextFloat());
        one o=new one(){
        public int m1(float a)
         {
            System.out.println(a);
            return s.nextInt();
         }
     public int m2(int b)
    {
        System.out.println(b);
        return s.nextInt();
    }
            
        };
        one.two ot=new one.two()
        {
        public String m5(float a)
         {
        System.out.println(a);
        return s.next();
         }
        };
        one.three to=new one.three()
        {
        public void m6(float a)
        {
        System.out.println(a);
         }
        };
        System.out.println(o.m1(s.nextFloat()));
        System.out.println(o.m2(s.nextInt()));
        System.out.println(one.m3(s.nextBoolean()));
        System.out.println(ot.m5(s.nextFloat()));
        to.m6(s.nextFloat());
        one.two ot1=(a) ->
        {
        System.out.println(a);
        return s.next();
         
        };
        one.three to2=(a) ->
        {
        System.out.println(a);
         
        };
        System.out.println(ot1.m5(s.nextFloat()));
        to2.m6(s.nextFloat());
        
    }
}