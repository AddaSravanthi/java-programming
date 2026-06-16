/* i/p:a={10,5,4,10,7,6,7,11,8}
   o/p: {5,4,6,11,8}  and {10,7}*/
import java.util.*;
public class A
{
    public static void main(String[] args)
    {
        ArrayList <Integer> a1=new ArrayList<>();
        a1.add(10);
        a1.add(5);
        a1.add(4);
        a1.add(10);
        a1.add(7);
        a1.add(6);
        a1.add(7);
        a1.add(11);
        a1.add(8);
        ArrayList <Integer> u=new ArrayList<>();
        ArrayList <Integer> d=new ArrayList<>();
        for(int i=0;i<a1.size();i++)
        {
            int c=0;
            for(int j=0;j<a1.size();j++)
            {
                if(a1.get(i).equals(a1.get(j)))
                    c++;
            }
            if(c==1)
                u.add(a1.get(i));
            else
            {
                if(!d.contains(a1.get(i)))
                    d.add(a1.get(i));
            }
        }
        for(int a:u)
            System.out.print(a+" ");
        System.out.println();
        for(int a:d)
            System.out.print(a+" ");
    }
}
/*
import java.util.*;
class A
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int [n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        ArrayList <Integer> al=new ArrayList<>();
        ArrayList <Integer> al2=new ArrayList<>();
        for(int i=0;i<a.length;i++)
        {
            if(!al.contains(a[i]))
            {
                al.add(a[i]);
            }
            else
            {
                if(!al2.contains(a[i]))
                al2.add(a[i]);
            }
        }
        for(int i=0;i<al.size();i++)
        {
            if(!al2.contains(al.get(i)))
            {
                System.out.print(al.get(i)+" ");
            }
        }
        System.out.println();
        for(int i=0;i<al.size();i++)
        {
            if(al2.contains(al.get(i)))
            {
                System.out.print(al.get(i)+" ");
            }
        }
    }
       }
         */