import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int c=1;
        
        for(int i=1;i<=n;i++)
        {
            if(i%2==1)
            {
                for(int j=1;j<=n;j++)
                {
                    System.out.print(c+++" ");
                }
            }
            else{
                 int t=n+c-1;
                for(int j=1;j<=n;j++)
                {
                    System.out.print(t--+" ");
                }
                 c=c+n;
            }
            System.out.println();
           
        }
    }
}