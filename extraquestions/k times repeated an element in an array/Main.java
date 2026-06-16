//k times repeated an element in an array
import java.util.*;
class Main
{
public static void main(String[]args)
{

    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int a[]=new int[n];
    for(int i=0;i<n;i++)
    a[i]=sc.nextInt();
    
    int k=sc.nextInt();
    if(k<=0)
    {
        System.out.print("Invalid Kth Value");
        return;
    }
    for(int i=0;i<n;i++)
    {
        int c=0,d=0;
        for(int j=i;j>=0;j--)
        {
            if(a[i]==a[j])
            c++;
        }
        for(int j=0;j<n;j++)
        {
            if(a[i]==a[j])
            {
                d++;
            }
        }
        /*if(c==1)
        {
            for(int j=i+1;j<n;j++)
            {
                if(a[i]==a[j])
                c++;
            }
            if(c==k)
            System.out.print(a[i]+" ");
        }*/
        if(d==k && c==1)
        {
            System.out.print(a[i]+" ");
        }
    }
   
    
}
}