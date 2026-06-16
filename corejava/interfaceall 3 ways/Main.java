/*3. Create a Java Application where we have three functional interfaces,
provide implementations for 1 interface using Traditional approach, 
2nd Interface using Anonymous inner class and 3" Interface by using 
Lambda Expressions. Provide dynamic inputs.*/
import java.util.Scanner;
interface One {
int m1(int a);
}
interface Two {
float m2(int a);
}

interface Three {
long m3(int a);
}
class Main implements One
{
    static Scanner s=new Scanner(System.in);
    public int m1(int a)
    {
        System.out.println(a);
        return s.nextInt();
    }
    public static void main(String args[])
    {
        Two t=new Two()
        {
           public float m2(int a)
           {
               System.out.println(a);
               return s.nextFloat();
           }
        };
        Three ot=(a) ->
        {
          System.out.println(a);
          return s.nextLong();
        };
        Main m=new Main();
        System.out.println(m.m1(s.nextInt()));
        System.out.println(t.m2(s.nextInt()));
        System.out.println(ot.m3(s.nextInt()));
    }
}