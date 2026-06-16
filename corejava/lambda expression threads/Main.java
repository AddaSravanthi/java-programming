/*Create a Java where we need to create two custom defined threads by using lambda expression, 
by using first thread we have to perform addition of 3 integer values of an integer Array
and we have to raise and handle ArrayIndexOutOfBoundsException, then using 2nd thread 
we have to compare two string values then raise and handle Null pointer exception.*/
import java.util.*;
class Main
{
    public static void main(String args[]) throws InterruptedException
    {
        Scanner s=new Scanner(System.in);
        Runnable r1=()->{
            try
            {
                int a[]={45,67,89};
                int sum=0;
                for(int i=0;i<=a.length;i++)
                {
                    sum=sum+a[i];
                }
                System.out.println(sum);
                
            }
            catch(ArithmeticException e){
                System.out.println(e);
            }
        };
        Runnable r=()->{
            try
            {
                String a="sravanthi";
                String b=null;
            
                    System.out.println(a.compareTo(b));
                
                
            }
            catch(NullPointerException e)
            {
                System.out.println(e);
            }
        };
        Thread t=new Thread(r1);
        Thread t1=new Thread(r);
        t.start();
        t.join();
        t1.start();
        
    }
}