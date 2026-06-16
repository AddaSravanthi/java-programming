import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a=0,b=1,c=0;
        for(int i=1;i<=n;i++)
        {
            while(c<i)
            {
                c=a+b;
                a=b;
                b=c;
            }
            if(c!=i)
            {
                System.out.print(i+" ");
            }
        }
        
    }
}