import java.util.*;
abstract class Ab{
    static Scanner sc=new Scanner(System.in);
    abstract int m1(String a);
    abstract String m2(float a);
    long m3(short a)
    {
        System.out.println(a);
        return sc.nextLong();
    }
}
interface I1
{
    boolean m4(int a);
    static float m5(double a)
    {
        System.out.println(a);
        return Ab.sc.nextFloat();
    }
}
public class Test
{
    static Scanner sc=Ab.sc;
    I1 display(Ab x)
    {
        System.out.println(x.m1(sc.next()));
        System.out.println(x.m2(sc.nextFloat()));
        System.out.println(x.m3(sc.nextShort()));
        
        I1 x1=(a)->{
            System.out.println(a);
            return sc.nextBoolean();
        };
        System.out.println(x1.m4(sc.nextInt()));
        System.out.println(I1.m5(sc.nextDouble()));
        return x1;
    }
	public static void main(String[] args) {
		Ab x=new Ab(){
		  int m1(String a)  
		  {
		      System.out.println(a);
		      return sc.nextInt();
		  }
		  String m2(float a)
		  {
		      System.out.println(a);
		      return sc.next();
		  }
		};
		Test obj=new Test();
		obj.display(x);
	}
}



