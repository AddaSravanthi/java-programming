/*1. Create a Java Application where we need to create an object for TreeSet, add
only integer type of values then display all these values in both ascending and
descending order.*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	TreeSet<Integer> x = new TreeSet<>();
	x.add(100);
	x.add(201);
	x.add(30);
	Iterator<Integer> y = x.iterator();
	while(y.hasNext()){
	    System.out.print(y.next()+" ");
	}
	System.out.println();
 	Iterator<Integer> z = x.descendingIterator();
 	while(z.hasNext()){
 	    System.out.print(z.next()+" ");
 	}
	}
}
