//6.	Find the average of all prime numbers from array.
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        int sum=0,c=0;
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        for(int i=0;i<n;i++)
        {
                /*int fc=0;
                for(int j=1;j<=a[i];j++)
                {
                    if(a[i]%j==0)
                    {
                        fc++;
                    }
                }
                if(fc==2)
                {
                System.out.print(a[i]+" ");
                c++;
                sum=sum+a[i];
                }*/
                int rev=0;
                int t=a[i];
                while(t!=0)
                {
                    int r=t%10;
                    rev=rev*10+r;
                    t=t/10;
                }
                if(rev==a[i])
                {
                    System.out.print(a[i]+" ");
                    c++;
                    sum=sum+a[i];
                }
            
        }
        System.out.println("sum:"+sum+" count:"+c);
        System.out.printf("%.3f",(float)sum/c);
    }
}