import java.util.*;
class Main
{
    public static void main(String args[])
    {
        //Write your code here.
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
            a[i]=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(a[i]%2==0)
                {
                    if(a[j]%2==0)
                    {
                        if(a[i]>a[j])
                            a[i]=a[i]+a[j]-(a[j]=a[i]);
                    }
                }
            }
        }
        for(int i=0;i<n;i++)
            System.out.print(a[i]+" ");
    }
}