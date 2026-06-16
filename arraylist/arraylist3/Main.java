/*3 Create a Java Application where we need to create an ArrayList Object by using
Integer as its Generic type, add 100 elements to it, and print all the elements
alternatively by using Iterator*/
import java.util.*;
public class Main
{
    public static void main(String[] args)
    {
        ArrayList<Integer> a1=new ArrayList<>();
        for(int i=0;i<=50;i++)
        {
            a1.add(i);
        }
        Iterator<Integer> itr=a1.iterator();
        while(itr.hasNext())
        {
            System.out.print(itr.next()+" ");
            if(itr.hasNext())
            {
                itr.next();
            }    
        }
    }
}