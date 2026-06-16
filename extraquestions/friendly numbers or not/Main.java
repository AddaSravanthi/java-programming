//given Numbes are friendly numbers or not
import java.util.Scanner;
class Main
{
    static int factsum(int n)
    {
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                sum=sum+i;
            }
        }
        return sum;
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=s.nextInt();
        if(factsum(n)==factsum(m))
        {
            System.out.println("friendly numbers");
        }
        else{
            System.out.print("not ");
        }
    }
}