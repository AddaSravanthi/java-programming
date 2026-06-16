import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();

        for(int i=1;i<=n;i++)
        {
            // Left letters
            for(int j=1;j<=i;j++)
            {
                char ch=(char)(j+64);
                System.out.print(ch+" ");
            }

            // Spaces
            for(int j=1;j<=2*(n-i)-1;j++)
            {
                System.out.print("  ");
            }

            // Right letters
            for(int j=i;j>=1;j--)
            {
                if(j==n && j==i)   // avoid repeating middle letter
                {
                    continue;
                }
                //char ch=(char)(j+64);
                System.out.print((char)(j+64)+" ");
            }

            System.out.println();
        }

        for(int i=n-1;i>=1;i--)
        {
            // Left letters
            for(int j=1;j<=i;j++)
            {
                char ch=(char)(j+96);
                System.out.print(ch+" ");
            }

            // Spaces
            for(int j=1;j<=2*(n-i)-1;j++)
            {
                System.out.print("  ");
            }

            // Right letters
            for(int j=i;j>=1;j--)
            {
                char ch=(char)(j+96);
                System.out.print(ch+" ");
            }

            System.out.println();
        }
    }
}