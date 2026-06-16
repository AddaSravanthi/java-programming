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
        int m=s.nextInt();
        int b[]=new int[m];
        for(int j=0;j<m;j++)
        {
            b[j]=s.nextInt();
        }
        int x[]=new int[n+m];
        for(int i=0;i<n;i++)
        {
            x[i]=a[i];
        }
        for(int j=0;j<m;j++)
        {
            x[n+j]=b[j];
        }
        for(int i :x)
        {
            System.out.print(i+" ");
        }
    }
}