/*3. Create a java application where we have one interface having 2 undefined methods 
having P&RT respectively. Inherit this interface into an abstract class having one
parameterized constructor. Inherit this abstract class into 3 concrete class 
and provide overriding for abstract methods. Now under the main method of separate 
class like defined threads with respect to Runnable interface invoke the overridden
methods from 3 concrete classes respectively. And 3 threads must execute one after
the other*/import java.util.*;
interface I1
{
    Scanner sc=new Scanner(System.in);
    int m1(String a);
    String m2(float a);
}
abstract class Ab implements I1
{
    Ab(int a)
    {
        System.out.println(a);
    }
}
class CC1 extends Ab
{
    CC1()
    {
        super(sc.nextInt());
    }
    public int m1(String a)
    {
        System.out.println(a);
        return sc.nextInt();
    }
    public String m2(float a)
    {
        System.out.println(a);
        return sc.next();
    }
}
class CC2 extends Ab
{
    CC2()
    {
        super(sc.nextInt());
    }
    public int m1(String a)
    {
       
        System.out.println(a);
        return sc.nextInt();
    }
    public String m2(float a)
    {
        System.out.println(a);
        return sc.next();
    }
}
class CC3 extends Ab
{
    CC3()
    {
        super(sc.nextInt());
    }
    public int m1(String a)
    {
        System.out.println(a);
        return sc.nextInt();
    }
    public String m2(float a)
    {
        System.out.println(a);
        return sc.next();
    }
}
public class Test
{
	public static void main(String[] args)throws InterruptedException {
		Runnable r1=()->{
		   CC1 x=new CC1();
		   System.out.println(x.m1(I1.sc.next()));
		   System.out.println(x.m2(I1.sc.nextFloat()));
		};
		Thread t1=new Thread(r1);
		Runnable r2=()->{
		    CC2 x=new CC2();
		   System.out.println(x.m1(I1.sc.next()));
		   System.out.println(x.m2(I1.sc.nextFloat()));
		};
		Thread t2=new Thread(r2);
		Runnable r3=()->{
		    CC3 x=new CC3();
		   System.out.println(x.m1(I1.sc.next()));
		   System.out.println(x.m2(I1.sc.nextFloat()));
		};
		Thread t3=new Thread(r3);
		t1.start();
		t1.join();
		t2.start();
		t2.join();
		t3.start();
	}
}


