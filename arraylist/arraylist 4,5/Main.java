/*4.Create a Java Application where we need to create two ArrayList Objects by
using Integer as its Generic type, add multiples of 2 to the first ArrayList and
multiples of 3 to the second ArrayList. Display the values of ArrayList2 which are
present in ArrayList1.
5. Create a Java Application where we need to create an ArrayList Object by using
Integer as its Generic type, add a few elements to it, and print all the elements
using the ForEach loop.
*/
import java.util.*;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> a1=new ArrayList<> ();
        ArrayList<Integer> a2=new ArrayList<> ();
        System.out.println("Enter first 10 - 2 multiples: ");
        for(int i=0;i<10;i++)
            a1.add(sc.nextInt());//a
        System.out.println("Enter first 10 - 3 multiples: ");
        for(int i=0;i<10;i++)
            a2.add(sc.nextInt());
        for(int i=0;i<10;i++)
        {
            if(a1.contains(a2.get(i)))
                System.out.println(a2.get(i));//4
        }
        /*using retain all
            a2.retainAll(a1);
            System.out.print(a2);
        */
        for(int i: a1)
            System.out.println(i);//5
    }
}