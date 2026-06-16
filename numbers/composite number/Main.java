//composite number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int fc=0;
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                fc++;
            }
        }
        if(fc>2)
        {
            System.out.print("composite number");
        }
        else{
            System.out.println("prime");
        }
    }
}