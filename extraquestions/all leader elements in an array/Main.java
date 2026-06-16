// all leader elemnts from an Array
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        if(n==0)
        {
            System.out.print("Invalid input");
        }
        else{
            int a[]=new int[n];
            for(int i=0;i<n;i++)
            {
                a[i]=s.nextInt();
                
            }
            int max=Integer.MIN_VALUE;
            for(int i=0;i<n;i++)
            {
                if(a[i]>max)
                {
                    max=a[i];
                    System.out.print(max+" ");
                }
            }
        }
    }
}