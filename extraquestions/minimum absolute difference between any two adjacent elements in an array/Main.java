//minimum absolute differnce between any two adjacent elemnets in an array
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
        for(int i=0;i<n-1;i++)
        {
            int d=Math.abs(a[i]-a[i+1]);
            if(d<min)
            {
              min=d;  
            }
        }
        System.out.print(min);
    }
}
/* maximum difference between any 2 adjacent elemnetsin an array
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
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n-1;i++)
        {
            int d=Math.abs(a[i]-a[i+1]);
            if(d>max)
            {
              max=d;  
            }
        }
        System.out.print(max);
    }
}*/