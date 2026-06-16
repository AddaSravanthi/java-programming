/* game i/p={10,5,7,8,9,11,14,22,11}
    p1=10+22+7+14+11=64
    p2=11+5+8+9=33
    64-33=31
*/
import java.util.*;
public class A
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
        int p1=0,p2=0,c=0;
        while(!a1.isEmpty())
        {
            int x=a1.remove(0);
            if(c%2==0)
                p1=p1+x;
            else
                p2=p2+x;
            c++;
            if(x%2==0)
                Collections.reverse(a1);
        }
        System.out.print(Math.abs(p1-p2));
    }
}