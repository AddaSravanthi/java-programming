//largest subarray in the given array whose sum is equal to key value
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        int max=0,x=0,y=0;
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        System.out.print("Enter m value:");
        int m=s.nextInt();
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                int sum=0,c=0;
                for(int k=i;k<=j;k++)
                {
                    sum=sum+a[k];
                    c++;
                }
                if(sum==m && c>max)
                {
                    max=c;
                    x=i;
                    y=j;
                }
            }
        }
        for(int i=x;i<=y;i++)
        {
            System.out.print(a[i]+" ");
        }
            System.out.print(max);
        
    }
}