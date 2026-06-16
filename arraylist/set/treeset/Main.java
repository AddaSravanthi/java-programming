
import java.util.*;
public class Main
{
	public static void main(String[] args) 
	{
		TreeSet<Integer> ts=new TreeSet<>();
		ts.add(20);
		ts.add(1);
		ts.add(16);
		ts.add(18);
		ts.add(15);
		int k=18;
		Iterator itr=ts.iterator();
		while(itr.hasNext())
		    System.out.print(itr.next()+" ");
		System.out.println();
		Iterator itr1=ts.descendingIterator();
		while(itr1.hasNext())
		    System.out.print(itr1.next()+" ");
		System.out.println();
		System.out.println(ts.headSet(k));
		System.out.println(ts.tailSet(k,false));
		int a=15;
		System.out.println(ts.subSet(a ,false,k, false));
		System.out.println(ts.first());
		System.out.println(ts.last());
		System.out.println(ts.descendingSet());
		ts.add(36);
		ts.add(2);
		itr1=ts.descendingIterator();
		while(itr1.hasNext())
		    System.out.print(itr1.next()+" ");
		System.out.println();
		System.out.println(ts.higher(18));
		System.out.println(ts.lower(17));
		}
}
