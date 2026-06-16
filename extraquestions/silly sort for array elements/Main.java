// silly sort for array elemnets
import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        
        int n=sc.nextInt();
        
        int a[]=new int[n];
        
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        
        int n1=(n/2);
        
        
        for(int i=0;i<n1;i++)
        {
            for(int j=0;j<n1;j++)
            {
                if(a[j]>a[j+1])
                {
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                }
            }
        }
        if(n%2==1)
        {
            n1+=1;
        }
        
        for(int i=n1;i<n-1;i++)
        {
            for(int j=n1;j<n-1;j++)
            {
               if(a[j]>a[j+1])
                {
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                }
            
            }
        }
        
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}