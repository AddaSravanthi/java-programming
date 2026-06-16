//lcm of odd numbers in an Array
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        int d=0;
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            
            if(a[i]%2==1)
            {
               d++; 
                if(a[i]>max)
                 {
                     max=a[i];
                }
            }
        }
        for(int i=max;;i=i+max)
        {
            int e=0;
            for(int j=0;j<n;j++)
            {
                if(a[j]%2==1 && i%a[j]==0)
                {
                    e++;
                }
            }
            if(d==e)
            {
                System.out.print(i+" ");
                break;
            }
        }
    }
}