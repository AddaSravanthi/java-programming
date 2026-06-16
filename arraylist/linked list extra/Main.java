import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int a[]={11,20,11,20,11,30,20,11,24,30};
        LinkedList<Integer> li=new LinkedList<>();
        for(int i=0;i<a.length;i++)
        {
            int x=li.indexOf(a[i]);
            if(x==-1)
            {
                li.add(a[i]);
            }
            else{
                li.add(x,a[i]);
            }
        }
        for(int x:li)
        {
            System.out.print(x+" ");
        }
    }
}