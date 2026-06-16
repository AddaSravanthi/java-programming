import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            
            for(int j=1;j<=i;j++)
            {
                System.out.print((char)(j+64)+" ");
            }
            for(int j=1;j<=2*(n-i)-1;j++)
            {
                System.out.print("  ");
            }
            int d=i;
            for(int j=1;j<=i;j++)
            {
                char c=(char)(d+64);
                if(j==n)
                {
                    int k=i-1;
                    System.out.print((char)(k+64));
                    k--;
                }
                else
                {
                System.out.print(c+" ");
                }
                d--;
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            for(int j=1;j<=2*(n-i)-1;j++)
            {
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++)
            {
                
                System.out.print("*");
            }
            System.out.println();
        }
    }
}