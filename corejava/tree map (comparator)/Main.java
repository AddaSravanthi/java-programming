/*Create a java application where we need to create object of TreeMap class and
add multiple key value pairs, keys should be String, and values should be integer
then display all the key value pairs in descending order according to keys using
Comparator interface.*/
/*import java.util.*;

class Main{
    public static void main(String args[])
    {
        TreeMap<String,Integer> tm=new TreeMap<>(Collections.reverseOrder());
        tm.put("sravanthi",56);
        tm.put("Apple", 100);
        tm.put("Banana", 200);
        tm.put("Orange", 150);
        tm.put("Mango", 250);
        tm.put("Grapes", 180);
        for(Map.Entry<String,Integer> e:tm.entrySet())
        {
            System.out.println(e.getKey()+" "+e.getValue());
        }
        
    }
}*/
import java.util.*;

class Treecom implements Comparator<String>
{
    public int compare(String a,String b)
    {
        return b.compareTo(a);
    }
}
class Main{
    public static void main(String args[])
    {
        TreeMap<String,Integer> tm=new TreeMap<>(new Treecom());
        tm.put("sravanthi",56);
        tm.put("Apple", 100);
        tm.put("Banana", 200);
        tm.put("Orange", 150);
        tm.put("Mango", 250);
        tm.put("Grapes", 180);
        for(Map.Entry<String,Integer> e:tm.entrySet())
        {
            System.out.println(e.getKey()+" "+e.getValue());
        }
        
    }
}