import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            char ch=(char)(i+64);
            for(int j=1;j<=i;j++)
            {
                System.out.print(ch+++" ");
            }
            for(int j=1;j<=n-i;j++)
            {
                System.out.print("    ");
            }
            char c=(char)(i+64);
            for(int j=1;j<=i;j++)
            {
                System.out.print(c+++" ");
            }
            System.out.println();
        }
        for(int i=n-1;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("* ");
            }
            for(int j=1;j<=n-i;j++)
            {
                System.out.print("    ");
            }
            for(int j=1;j<=i;j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}