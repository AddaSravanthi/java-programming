/*Create a Java Application where we need to create an ArrayList Object by using
Integer as its Generic type, Add a few elements to it, then print all the values in ascending order.*/
import java.util.*;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> a1=new ArrayList<>();
        a1.add(10);
        a1.add(5);
        a1.add(7);
        a1.add(8);
        a1.add(9);
        a1.add(11);
        a1.add(14);
        a1.add(22);
        a1.add(11);
        for(int i=0;i<a1.size();i++)
        {
            for(int j=i+1;j<a1.size();j++)
            {
                if(a1.get(i)>a1.get(j))
                {
                    int t=a1.get(i);
                    a1.set(i,a1.get(j));
                    a1.set(j,t);
                }
            }
        }
        //Collections.sort(a1);
        for(int i=0;i<a1.size();i++)
        {
            System.out.print(a1.get(i)+" ");
        }
        System.out.println();
        //removing duplicates 
        for(int i=0;i<a1.size();i++)
        {
            int c=0;
            for(int j=i;j>=0;j--)
            {
                if(a1.get(i)==a1.get(j))
                {
                    c++;
                }
            }
            if(c==1)
            {
                System.out.print(a1.get(i)+" ");
            }
        }
       
        
    }
}
/*Using predefined method
collections.sort(a1);
*/