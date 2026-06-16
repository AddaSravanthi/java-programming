import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        PriorityQueue<Integer>pq=new PriorityQueue(Comparator.reverseOrder());
        /*for(int i=0;i<a.length-2;i++)
        {
            pq.add(a[i]);
            pq.add(a[i+1]);
            pq.add(a[i+2]);
            System.out.print(pq.poll()+" ");
            pq.clear();
        }*/
        for(int i=0;i<3;i++)
        {
            pq.add(a[i]);
        }
        for(int i=0;i<a.length-2;i++)
        {
            System.out.print(pq.peek()+" ");
            pq.remove(a[i]);
            if(a.length > i+3)
            {
            pq.add(a[i+3]);
            }
        }
        
    }
}