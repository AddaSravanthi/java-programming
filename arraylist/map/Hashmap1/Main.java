/*1. Create a Java Application where we need to create an object of HashMap class
add the values in the form of key-value pairs then display all keys and values.*/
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
		x.put(4,"fghj");
		System.out.println(x);
		
 	}
}
