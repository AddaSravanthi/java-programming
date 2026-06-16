/*9.	Swap every two elements in array. 
Ex: input: {8,7,5,1,5,2,6} output:{7,8,1,5,2,5,6}
*/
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
            a[i]=s.nextInt();
            
        }
        for(int i=0;i<n-1;i=i+2)
        {
            int t=a[i];
            a[i]=a[i+1];
            a[i+1]=t;
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(a[i]+" ");
        }
        
            
    }
}