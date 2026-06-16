/*. insert the given element in sorted array such that array should be remain sorted 
Input : [4 6 9 11 16] given element is 7 answer is: [4 6 7 9 11 16]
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
        int k=s.nextInt();
        boolean m=false;
        for(int i=0;i<n;i++)
        {
            if(a[i]==k)
            {
                m=true;
                break;
            }
        }
        if(m)
        {
            
        System.out.print("element already present");
            for(int j=0;j<n;j++)
            {
                System.out.print(a[j]+" ");
            }
            return;

        }
        int newa[]=new int[n+1];
        int i;
        for(i=0;i<n;i++)
        {
            
            if(a[i]>k)
            {
                break;
            }
            newa[i]=a[i];
        }
        newa[i]=k;
        for(int j=i;j<n;j++)
        {
            newa[j+1]=a[j];
        }
        for(int j=0;j<newa.length;j++)
        {
            System.out.print(newa[j]+" ");
        }
        
        
    }
}