/*2. Create a Java Application where we need to create a HashMap Object. Add a
few elements and then check whether a given Key element is present in the map
and then print the key-value pairs by using the entrySet method. And then print
only keys.*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashMap<Integer,String> x = new HashMap<>();
		x.put(1,"dfgh");
		x.put(2,"sdfg");
		x.put(3,"fghj");
		x.put(4,"fghj");
		x.put(5,"fghj");
	    System.out.println(x.containsKey(54));
	    x.entrySet().forEach((z) -> System.out.println(z.getKey()));
		
 	}
}
