import java.util.Scanner;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            int c=2;
            for(int j=1;j<=i;j++)
            {
                System.out.print(c+" ");
                c=c*2;
            }
            System.out.println();
        }
    }
}