/*Create a java application where we have one interface having 2 undefined methods 
having P&RT respectively. Inherit this interface into an abstract class having one 
parameterized constructor. Inherit this abstract class into 3 concrete class and provide 
overriding for abstract methods. Now under the main method of separate class like Test 
create 3 custom defined threads with respect to Runnable interface using lambda expression.
3 threads must invoke the overridden methods from 3 concrete classes respectively.
And 3 threads must execute one after the other.*/
import java.util.*;
interface one{
    static Scanner s=new Scanner(System.in);
    int m1(int a);
    int m2(float a);
}
abstract class Ab implements one
{
    Ab(int x)
    {
        System.out.println(x+" ");
    }
}
class A extends Ab
{
    A()
    {
       super(s.nextInt()); 
    }
    public int m1(int a){
        System.out.println(a+" ");
        return s.nextInt();
    }
    public int m2(float a)
    {
        System.out.println(a+" ");
        return s.nextInt();
    }
}
class B extends Ab
{
    B()
    {
       super(s.nextInt()); 
    }
    public int m1(int a){
        System.out.println(a+" ");
        return s.nextInt();
    }
    public int m2(float a)
    {
        System.out.println(a+" ");
        return s.nextInt();
    }
}
class C extends Ab
{
    C()
    {
       super(s.nextInt()); 
    }
    public int m1(int a){
        System.out.println(a+" ");
        return s.nextInt();
    }
    public int m2(float a)
    {
        System.out.println(a+" ");
        return s.nextInt();
    }
}
class Main {
    public static void main(String args[])
    {
       Scanner s=one.s;
       A a=new A();
       B b=new B();
       C c=new C();
       Runnable r=() ->
       {
           System.out.println(a.m1(s.nextInt()));
           System.out.println(a.m2(s.nextFloat()));
       };
       Thread t1=new Thread(r);
       Runnable r1=() ->
       {
           System.out.println(b.m1(s.nextInt()));
           System.out.println(b.m2(s.nextFloat()));
       };
       Thread t2=new Thread(r1);
       /*Runnable r3=() ->
       {
           System.out.println(c.m1(s.nextInt()));
           System.out.println(c.m2(s.nextFloat()));
       };
       Thread t3=new Thread(r3);*/
       Thread t3=new Thread()
       {
           public void run()
           {
                System.out.println(c.m1(s.nextInt()));
                 System.out.println(c.m2(s.nextFloat()));
           }
       };
       try{
           t1.start();
           t1.join();
           t2.start();
           t2.join();
           t3.start();
       }
       catch(InterruptedException e)
       {
           System.out.println(e);
       }
    }
}

/*import java.util.*;

interface one {
    static Scanner s = new Scanner(System.in);

    int m1(int a);
    int m2(float a);
}

abstract class Ab implements one {
    Ab(int x) {
        System.out.println("Constructor value: " + x);
    }
}

class A extends Ab {
    A(int x) {
        super(x);
    }

    public int m1(int a) {
        System.out.println("A m1: " + a);
        return s.nextInt();
    }

    public int m2(float a) {
        System.out.println("A m2: " + a);
        return s.nextInt();
    }
}

class B extends Ab {
    B(int x) {
        super(x);
    }

    public int m1(int a) {
        System.out.println("B m1: " + a);
        return s.nextInt();
    }

    public int m2(float a) {
        System.out.println("B m2: " + a);
        return s.nextInt();
    }
}

class C extends Ab {
    C(int x) {
        super(x);
    }

    public int m1(int a) {
        System.out.println("C m1: " + a);
        return s.nextInt();
    }

    public int m2(float a) {
        System.out.println("C m2: " + a);
        return s.nextInt();
    }
}

// Thread for A
class T1 extends Thread {
    A obj;
    T1(A obj) {
        this.obj = obj;
    }

    public void run() {
        System.out.println(obj.m1(1));
        System.out.println(obj.m2(1.1f));
    }
}

// Thread for B
class T2 extends Thread {
    B obj;
    T2(B obj) {
        this.obj = obj;
    }

    public void run() {
        System.out.println(obj.m1(2));
        System.out.println(obj.m2(2.2f));
    }
}

// Thread for C
class T3 extends Thread {
    C obj;
    T3(C obj) {
        this.obj = obj;
    }

    public void run() {
        System.out.println(obj.m1(3));
        System.out.println(obj.m2(3.3f));
    }
}

class Main {
    public static void main(String args[]) throws Exception {

        A a = new A(10);
        B b = new B(20);
        C c = new C(30);

        T1 t1 = new T1(a);
        T2 t2 = new T2(b);
        T3 t3 = new T3(c);

        // Sequential execution
        t1.start();
        t1.join();

        t2.start();
        t2.join();

        t3.start();
        t3.join();
    }
}*/