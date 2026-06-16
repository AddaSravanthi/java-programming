/*1. Create a java application where we need to create object for LinkedHashSet
class and add only Integer type of values, Create second object for
LinkedHashset add only Integer values including the values of previous object of
LinkedHashSet then display all these values including the sum of all these values
by using iterator.*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		LinkedHashSet<Integer> x = new LinkedHashSet<>();
		for(int i=1;i<=5;i++)
		    x.add(sc.nextInt());
		LinkedHashSet<Integer> y = new LinkedHashSet<>(x);
	    for(int i=1;i<=5;i++)
		    y.add(sc.nextInt());
		 int sum = 0;
	   Iterator<Integer> z = y.iterator();
	   while(z.hasNext()){
	       int c= z.next();
	       System.out.print(c+" ");
	       sum += c;
	   }
	   System.out.println(sum);
	    
		
	}
}

