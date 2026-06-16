//coverting even array numbers to binary
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=Math.abs(s.nextInt());
        }
        for(int i=0;i<n;i++)
        {
            if(a[i]%2==0)
            {
                int t=a[i];
                String bin="";
                while(t!=0)
                {
                    int r=t%2;
                    bin=r+bin;
                    t=t/2;
                }
                System.out.println("Binary value of "+a[i]+" "+bin);
            }
        }
    }
}   