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
        /*for(int i=0;i<n-1;i++)
        {
            int c=0;
            for(int j=0;j<n-i-1;j++)
            {
                if(a[j]>a[j+1])
                {
                    c++;
                    int t=a[j];
                    a[j]=a[j+1];
                    a[j+1]=t;
                }
            }
            if(c==0)
            {
                break;
            }
        }
        for(int x:a)
        {
            System.out.print(x+" ");
        }*/
        Arrays.sort(a);
        for(int x:a)
        {
            System.out.print(x+" ");
        }
    }
}