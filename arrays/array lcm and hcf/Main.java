//lcm and hcf of an array elemnts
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
            if(a[i]>max)
            {
                max=a[i];
            }
            if(a[i]<min)
            {
                min=a[i];
            }
        }
        for(int i=min;i>=1;i--)
        {
            int c=0;
            for(int j=0;j<n;j++)
            {
                if(a[j]%i==0)
                {
                    c++;
                }
            }
            if(c==n)
            {
                System.out.print(i+" ");
                break;
            }
        }
        for(int i=max; ;i=i+max)
        {
            int d=0;
            for(int j=0;j<n;j++)
            {
                if(i%a[j]==0)
                {
                    d++;
                }
            }
            if(d==n)
            {
                System.out.print(i+" ");
                break;
            }
        }
    }
}