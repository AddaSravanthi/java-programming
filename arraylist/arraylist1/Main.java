/*1. Create a Java Application where we need to create an ArrayList Object and
perform the following operations
a. Add five elements to the ArrayList Object
b. Print the ArrayList
c. Remove the element from the second index
d. Add a new element in the second index
e. Replace the third index with a new element.
f. Print the ArrayList by using Iterator.*/
import java.util.*;
public class A
{
    public static void main(String[] args)
    {
        ArrayList<Integer> a1=new ArrayList<> ();
        a1.add(21);//a
        a1.add(22);
        a1.add(23);
        a1.add(24);
        a1.add(25);
        System.out.println(a1);//b
        a1.remove(1);//c
        //printing using for loop
        for(int i=0;i<a1.size();i++)
                System.out.print(a1.get(i)+" , ");
        System.out.println();
        a1.add(1,2);//d
        //printing using for each
        for(Integer x: a1)
            System.out.print(x+" , ");
        System.out.println();
        a1.set(2,3);//e
        //using for each method
        a1.forEach((x)->System.out.print(x+" , "));
        System.out.println();
        //using ITERATOR
        Iterator <Integer> itr=a1.iterator();//f
        while(itr.hasNext())
            System.out.print(itr.next()+" , ");
        System.out.println();
        //Using while loop-is empty
        while(!a1.isEmpty())
            System.out.print(a1.remove(0)+" , ");
    }
}