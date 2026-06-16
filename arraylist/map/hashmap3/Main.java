/*3. Create a Java Application where we need to create an object of LinkedHashMap
class add the values in the form of key-value pairs then create a second object of
Linked HashMap add the values including the previous object of Linked
HashMap then display only keys.*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		LinkedHashMap<Integer,String> x = new LinkedHashMap<>();
		x.put(1,"dfgh");
		x.put(2,"sdfg");
		x.put(3,"fghghj");
		x.put(4,"fghj");
		x.put(5,"fghj");
	    LinkedHashMap<Integer,String> y = new LinkedHashMap<>(x);
	    y.put(7,"ghj");
	    y.put(8,"wer");
	    y.entrySet().forEach((z) -> System.out.println(z.getKey()));
		
 	}
}
