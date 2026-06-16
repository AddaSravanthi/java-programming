/*2. Create a Java Application Where we need to create a TreeSet Object and
perform the following operations:
a. Add a few elements to it.
b. Retrieve the values which are less than a given value and greater than a
given value.
c. Retrieve the values that are in between the range of two specific values
d. Retrieve the first and last elements
e. Remove the first and last elements
f.Convert the set to descending order and add two elements
g. Print the set in descending order by using a descending iterator
h. Print the value that is next greater than the given value
i.Print the value that is next lesser than the given value.*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		
		TreeSet<Integer> x = new TreeSet<>();
		
		x.add(100);
		x.add(50);
		x.add(200);
		x.add(150);
		x.add(25);
		
		System.out.println("Original Set: " + x);
		
		System.out.println("Less than 100: " + x.headSet(100));
		System.out.println("Greater than 100: " + x.tailSet(100));
		
		System.out.println("Between 50 and 150: " + x.subSet(50, 150));
		
		System.out.println("First: " + x.first());
		System.out.println("Last: " + x.last());
		
		x.pollFirst();
		x.pollLast();
		System.out.println("After removing first & last: " + x);
		
		NavigableSet<Integer> desc = x.descendingSet();
		desc.add(300);
		desc.add(10);
		
		System.out.println("After adding in descending set: " + desc);
		
		System.out.println("Descending using iterator:");
		Iterator<Integer> it = x.descendingIterator();
		while(it.hasNext()){
		    System.out.println(it.next());
		}
		
		System.out.println("Next greater than 100: " + x.higher(100));
		System.out.println("Next smaller than 100: " + x.lower(100));
	}
}
