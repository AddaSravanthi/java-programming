/*Smallest even number in given array without using Integer.MIN_VALUE and MAX_VALUE*/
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
        int min=0,max=0;
        boolean b=false;
        for(int i=0;i<n;i++)
        {
            if(a[i]%2==0)
            {
                min=a[i];
                max=a[i];
                b=true;
                break;
            }
        }
        if(b)
        {
            for(int i=0;i<n;i++)
            {
                if(a[i]%2==0)
                {
                    if(a[i]>max)
                    {
                        max=a[i];
                    }
                    if(a[i]<min)
                    {
                        min=a[i];
                    }
                }
            }
            System.out.print(min+" "+max);
        }
        else{
            System.out.println("not found");
        }
        
    }
}
