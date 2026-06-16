/*2. Create a java application where we have an array of integer remove duplicate
elements and preserve the order of the remaining elements using a
LinkedHashSet.*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    int a[] = {1,2,3,4,4,3,2,5};
		LinkedHashSet<Integer> y = new LinkedHashSet<>();
		for(int i=0;i<a.length;i++)
		    y.add(a[i]);
	    
	   Iterator<Integer> z = y.iterator();
	   while(z.hasNext()){
	       int c= z.next();
	       System.out.print(c+" ");
	      
	   }
	
	    
		
	}
}