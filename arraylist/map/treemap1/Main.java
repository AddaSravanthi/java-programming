/*4. Create a Java Application where we need to create an object of the TreeMap
class add the values then display all the values in both ascending and
descending order.*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	TreeMap<Integer,String> x = new TreeMap<>();
	    x.put(13,"hii");
		x.put(2,"hwllo");
		x.put(31,"byee");
		x.put(14,"wake");
		x.put(5,"dfg");
		System.out.println(x);
		System.out.println(x.descendingMap());
	   
	}
}
