// beers question
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int k=3;
        int c=n/100;
        n=c;
        while(n>=k)
        {
            int x=n/k;
            int y=n%k;
            c=c+x;
            n=x+y;
        }
        System.out.print(c);
        
    }
}