import java.util.*;
class Main
{
    public static void main(String args[])
    {
        ArrayDeque<Integer> d=new ArrayDeque();
        d.offerFirst(10);
        d.offerLast(23);
        d.offerFirst(45);
        d.offerFirst(20);
        d.offerLast(26);
        d.offerFirst(50);
        System.out.print(d);
        ArrayDeque<Integer> q=new ArrayDeque(d);
        while(!q.isEmpty())
        {
            System.out.print(q.poll)
        }
    }
}