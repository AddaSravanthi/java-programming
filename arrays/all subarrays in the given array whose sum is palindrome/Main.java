//all subarrays in the given array whose sum is palindrome
import java.util.Scanner;
class Main
{
    static boolean ispalin(int n)
    {
        int t=n;
        int rev=0;
        while(t!=0)
        {
            int r=t%10;
            rev=rev*10+r;
            t=t/10;
        }
        if(rev==n)
        {
            return true;
        }
        else{
            return false;
        }
        
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                int sum=0;
                for(int k=i;k<=j;k++)
                {
                    sum=sum+a[k];
                }
                if(ispalin(sum))
                {
                    for(int k=i;k<=j;k++)
                 {
                System.out.print(a[k]+" ");
                }
                System.out.println();
                }
            }
        }
        
    }
}