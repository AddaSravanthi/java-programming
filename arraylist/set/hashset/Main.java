/*Create a Java Application where we need to create a Hashset Object (Raw type),
add a few elements to it, and print the HashSet.*/
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        //int n=s.nextInt();
       /* HashSet hs=new HashSet();
        hs.add(10);
        hs.add("sravs");
        hs.add(56.46);
        System.out.print(hs);*///1
       /* HashSet<Integer> hs=new HashSet();
        for(int i=0;i<n;i++)
        {
            hs.add(s.nextInt());
        }
        for(int i:hs)
        {
            System.out.print(i+" ");
        }
        System.out.println();
        Iterator<Integer> itr=hs.iterator();
        while(itr.hasNext())
        {
            System.out.print(itr.next()+" ");
        }*///2
       /*HashSet hs=new HashSet();
        hs.add(10);
        hs.add("sravs");
        hs.add(56.46);
        hs.add(10);
        hs.add(40);
        hs.add(50);
        hs.add(null);
        hs.add(null);
        Iterator<Integer> itr=hs.iterator();
        while(itr.hasNext())
        {
            System.out.print(itr.next()+" ");
        }*/ //3
        HashSet<Integer> h=new HashSet();
        for(int i=0;i<5;i++)
        {
                h.add(s.nextInt());
        }
        HashSet<Integer> hs=new HashSet();
        for(int i=2;i<5;i++)
        {
                hs.add(s.nextInt());
        }
        h.retainAll(hs);
        System.out.print(h);
        
    }
}