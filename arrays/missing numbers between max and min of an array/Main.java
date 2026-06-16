/*print first 4 missing number in a given array i/p={4,9,7,6,22,29,11} o/p={5,8,10,12}
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            if(a[i]<min)
            {
                min=a[i];
            }
        }
        int c=0;
        System.out.print("Enter k");
        int k=s.nextInt();
        
        while(c<k)
        {
            min++;
            int i;
            for(i=0;i<n;i++)
            {
                if(a[i]==min)
                break;
            }
            if(i==n)
            {
                c++;
                System.out.print(min+" ");
            }
        }
    }
}*/
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            if(a[i]<min)
            {
                min=a[i];
            }
            if(a[i]>max)
            {
                max=a[i];
            }
        }
        int c=0;
        /*System.out.print("Enter k");
        int k=s.nextInt();*/
        
        while(min<max)
        {
            min++;
            int i;
            for(i=0;i<n;i++)
            {
                if(a[i]==min)
                break;
            }
            if(i==n)
            {
                c++;
                System.out.print(min+" ");
            }
        }
    }
}