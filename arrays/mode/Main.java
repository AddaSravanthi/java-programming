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
        int m=0;
        for(int i=0;i<n;i++)
        {
            int f=0;
            for(int j=0;j<n;j++)
            {
                if(a[i]==a[j])
                {
                    f++;
                }
            }
            if(f>max)
            {
                max=f;
                m=a[i];
            }
        }
        System.out.print(m+" ->"+max);
    }
}