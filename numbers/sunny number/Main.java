// sunny Number
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int t=n+1;
        int i;
        for(i=1;i*i<t;i++)
        {
            
        }
        if(i*i==t)
        {
            System.out.print("sunny number");
        }
        else{
            System.out.print("not a sunny number");
        }
    }
}