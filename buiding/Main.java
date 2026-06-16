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
        int b[]=new int[n];
        int max=Integer.MIN_VALUE;
        int k=0;
        for(int i=n-1;i>=0;i--)
        {
            if(a[i]>max)
            {
                b[k++]=i;
                max=a[i];
            }
        }
        for(int i=k-1;i>=0;i--)
        {
            System.out.print(b[i]+" ");
        }
    }
}