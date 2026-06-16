import java.util.*;
class Main
{
    public static void main(String args[])
    {
        LinkedList<Integer> li=new LinkedList<>();
        li.add(10);
        li.add(20);
        li.add(30);
        li.add(40);
        li.add(50);
        li.add(140);
        System.out.println(li);
        li.remove(1);
        System.out.println(li);
        li.add(1,70);
        System.out.println(li);
        li.set(3,90);
        System.out.println(li);
        ListIterator<Integer> litr=li.listIterator();
        while(litr.hasNext())
        {
            System.out.print(litr.next()+" ");
        }
        System.out.println();
        while(litr.hasPrevious())
        {
            System.out.print(litr.previous()+" ");
        }
        System.out.println();
        // 2nd question
        li.remove(li.size()/2);
        if(li.size()%2==1)
        {
            li.remove(li.size()/2);
        }
        System.out.println(li);
        //3rd question
        //li.pollFirst();
        //li.pollLast();
        li.removeFirst();
        li.removeLast();
        System.out.println(li);
        li.add(55);
        li.add(67);
        li.add(43);
        li.add(78);
        for(Integer x:li)
        {
            System.out.print(x+" ");
        }
        System.out.println();
        //4thquestion
        for(int i=0;i<li.size();i++)
        {
            for(int j=i+1;j<li.size();j++)
            {
                if(li.get(i)>li.get(j))
                {
                    int t=li.get(i);
                    li.set(i,li.get(j));
                    li.set(j,t);
                }
            }
        }
        System.out.print(li);
    }
}
