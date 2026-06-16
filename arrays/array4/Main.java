//4.	Find the sum of all odd numbers from array.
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
            if(a[i]%2==1)
            {
                System.out.print(a[i]+" ");
                c++;
                sum=sum+a[i];
            }
        }
        System.out.print("sum:"+sum+" count:"+c);
    }
}