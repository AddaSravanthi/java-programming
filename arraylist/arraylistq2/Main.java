/*LIST ITERATOR*/
import java.util.*;
class Main
{
    public static void main(String args[])
    {
        ArrayList<Integer> a=new ArrayList<Integer>();
        for(int i=1;i<=100;i++)
        {
            a.add(i);
        }
        ListIterator<Integer> itr=a.listIterator();
        while(itr.hasNext())
        {
            System.out.print(itr.next()+" ");
        }
        System.out.println();
        while(itr.hasPrevious())
        {
            System.out.print(itr.previous()+" ");
        }
        /*ListIterator<Integer> itr=a.listIterator(a.size());
        while(itr.hasPrevious())
        {
            System.out.print(itr.previous()+" ");
        }
        System.out.println();
        while(itr.hasNext())
        {
            System.out.print(itr.next()+" ");
        }*/
    }
}