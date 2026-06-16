//vector
import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Vector<Integer> v=new Vector<>();
        v.add(10);
         v.add(40);
          v.add(34);
           v.add(44);
            v.add(20);
             v.add(60);
             System.out.print(v);
             System.out.println();
             Enumeration<Integer> e=v.elements();
             while(e.hasMoreElements())
             {
                 System.out.print(e.nextElement()+" ");
             }
    }
}