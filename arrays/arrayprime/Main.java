import java.util.Scanner;
class Main
{
    static int isprime(int n)
    {
        int c=0;
        for(int i=2; ;i++)
        {
            int fc=0;
            for(int j=1;j<=i;j++)
            {
                if(i%j==0)
                {
                    fc++;
                }
            }
            if(fc==2)
            {
                c++;
            }
            if(c==n)
            {
                return i;
            }
        }
    } 
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int x[]=new int[n];
        for(int i=0;i<n;i++)
        {
             x[i]=isprime(i+1);
        }
        for(int i=0;i<x.length;i++)
        {
            System.out.print(x[i]+" ");
        }
        
        
    }
}