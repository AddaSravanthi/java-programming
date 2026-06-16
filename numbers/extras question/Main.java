// first digit after decimal value
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        float n=s.nextFloat();
        double a=n*1000;
        int b=(int)a;
        int c=0;
        while(b!=0)
        {
            int r=b%10;
            c++;
            if(c==3)
            {
                System.out.print(r);
                break;
            }
            b=b/10;
        }
    }
}