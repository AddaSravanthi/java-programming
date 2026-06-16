// lucky numbers in the given array i.e frequency of the elemnet equal to its value
/*import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=0;
        if(n<=0)
        {
            System.out.print("invalid input.");
            return;
        }
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(a[i]>a[j])
                {
                    int t=a[i];
                    a[i]=a[j];
                    a[j]=t;
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            int c=0;
            for(int j=0;j<n;j++)
            {
                if(a[i]==a[j])
                {
                    c++;
                }
            }
            boolean b=false;
            for(int k=0;k<i;k++)
            {
                if(a[k]==a[i])
                {
                    b=true;
                    break;
                }
            }
            if(a[i]==c && !b)
            {
                m++;
                if(m==1)
                {
                    System.out.print(a[i]+" ");
                }
                else{
                    System.out.print(","+a[i]);
                }
            }
        }
        if(m==0)
        {
            System.out.print("no lucky numbers in this array");
        }
    }
}*/
// lucky numbers in the given array i.e frequency of the elemnet equal to its value
import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=0,k=0;
        if(n<=0)
        {
            System.out.print("invalid input.");
            return;
        }
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=Math.abs(s.nextInt());
        }
        Arrays.sort(a);
        for(int i=0;i<n;i++)
        {
            int c=0;
            for(int j=i;j>=0;j--)
            {
                if(a[i]==a[j])
                {
                    c++;
                }
            }
            if(c==1)
            {
                    int d=0;
                    for(int j=0;j<n;j++)
                    {
                        if(a[i]==a[j])
                        {
                            d++;
                        }
                    }
                    if(a[i]==d)
                    {
                        k++;
                        
                        if(k==1)
                        {
                            System.out.print(a[i]);
                        }
                        else{
                            System.out.print(","+a[i]);
                        }
                    }
                
            }
        }
        if(k==0)
        {
            System.out.print("no lucky numbers in this array");
        }
    }
}