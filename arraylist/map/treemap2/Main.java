/*5. Create a Java Application where we need to create an object for the TreeMap
insert some values to it and then print the values using the Entry interface and
then, get the values of the map which are less than a given key and get the
higher key than a specific value.*/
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
        for(Map.Entry<Integer,String> y : x.entrySet())
            System.out.println(y.getKey()+" "+y.getValue());
		System.out.println(x.lowerEntry(31));
		System.out.println(x.higherEntry(5));
		

	   
	}
}
