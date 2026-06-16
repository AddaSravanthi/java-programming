/*Input: {3,4,2,1,3,5}, Output: {3,16,8,1,243,15625}
Explanation : {3^1, 4^2,2^3,1^4,3^5,5^6}={3,16,8,1,243,15625}*/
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
        int c=1;
        for(int i=0;i<n;i++)
        {
            a[i]=(int)Math.pow(a[i],c++);
            
        }
        int d=0;
        for(int i=0;i<n;i++)
        {
            d++;
            if(d==1)
            System.out.print(a[i]+" ");
            else
            System.out.print(","+a[i]+" ");
        }
        
    }
}
