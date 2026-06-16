import java.util.*;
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
        for(int i=0;i<n-1;i++)
        {
            for(int j=i+1;j>0;j--)
            {
                if(a[j]<a[j-1])
                {
                    int t=a[j];
                    a[j]=a[j-1];
                    a[j-1]=t;
                }
                else{
                    break;
                }
            }
        }
        for(int i:a)
        {
            System.out.print(i+" ");
        }
    }
}