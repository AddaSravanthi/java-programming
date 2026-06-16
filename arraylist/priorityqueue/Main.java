import java.util.*;
class Main{
    public static void main(String args[])
    {
        PriorityQueue<Integer>pq=new PriorityQueue();
        pq.offer(10);
        pq.offer(20);
        pq.offer(50);
        pq.offer(67);
        pq.offer(4);
        System.out.print(pq);
        System.out.println();
        for(int i:pq)
        {
            System.out.print(i+" ");
        }
        System.out.println();
        while(!pq.isEmpty())
        {
            System.out.print(pq.poll()+" ");
        }
    }
}