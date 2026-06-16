/*13.	Find the sum of the same position values in a given two arrays?*/
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        int b[]=new int[n];
        int c[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
            b[i]=s.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            
            c[i]=a[i]+b[i];
                
                
            
        }
        for(int i=0;i<n;i++)
        {
        System.out.print(c[i]+" ");
        }
    }
}