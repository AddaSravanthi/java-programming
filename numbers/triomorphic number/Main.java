//triomorphic Number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int cube=n*n*n;
        int t=n;
        int c=0;
        while(t!=0)
        {
           c++;
           t=t/10;
        }
        int div=1;
        for(int i=1;i<=c;i++)
        {
            div=div*10;
        }
        if(cube%div==n)
        {
            System.out.print("Trimorphic number");
        }
        else{
            System.out.println("not a Triomorphic number");
        }
    }
}