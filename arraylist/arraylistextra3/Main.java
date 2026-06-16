/*remove 4 multiples from arraylist
i/p:10,5,4,9,8,12,16,20,22
o/p:10,5,9,22*/

import java.util.*;
class A
{
    public static void main(String[] args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(5);
        al.add(4);
        al.add(9);
        al.add(8);
        al.add(12);
        al.add(16);
        al.add(20);
        al.add(22);
        for(int i=0;i<al.size();i++)
        {
            //System.out.print(al.get(i)+" ");
            if(al.get(i)%4==0)
            {
                al.remove(i);
                i--;
            }
        }
        //System.out.println();
        for(int i=0;i<al.size();i++)
            System.out.print(al.get(i)+" ");
    }
}
/* Using predicate
al.removeIf((x)->x%4==0)*/