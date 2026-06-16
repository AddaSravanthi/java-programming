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
            for(int j=1;j<=n-i;j++)
            {
                System.out.print("    ");
            }
            /*int d=i;
            for(int j=1;j<=i;j++)
            {
                char c=(char)(d+64);
                System.out.print(c+" ");
                d--;
                
            }*/
            for(int j=i;j>=1;j--)
            {
                System.out.print((char)(j+64)+" ");
                
            }
            
            System.out.println();
        }
        for(int i=n-1;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print((char)(j+96)+" ");
            }
            for(int j=1;j<=n-i;j++)
            {
                System.out.print("    ");
            }
            int d=i;
            for(int j=1;j<=i;j++)
            {
                char c=(char)(d+96);
                System.out.print(c+" ");
                d--;
            }
            System.out.println();
        }
    }
}