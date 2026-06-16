import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            int c=i;
            for(int j=1;j<=i;j++)
            {
                int d=c%26;
                if(d==0)
                {
                    System.out.print('Z'+" ");
                }
               else{
                    System.out.print((char)(d+64)+" ");
               }
                c=c+(n-j);
            }
            System.out.println();
        }
    }
}