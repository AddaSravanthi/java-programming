// printing all the fibonacci elements in the given array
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
        int d=0;
        for(int i=0;i<n;i++)
        {
            int a1=0,b=1;
            while(a1<a[i])
            {
                int c=a1+b;
                a1=b;
                b=c;
            }
            if(a1==a[i])
            {
                System.out.print(a[i]+" ");
                d++;
            }
        }
        if(d==0)
        {
            System.out.print("no fibonacci elements");
        }
    }
}