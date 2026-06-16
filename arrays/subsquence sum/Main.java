// subsquence sum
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
        int k=(int)Math.pow(2,n);
        for(int i=1;i<k;i++)
        {
            int t=i,c=0,sum=0;
            while(t!=0)
            {
                int r=t%2;
                if(r==1)
                {
                    
                    System.out.print(a[c]+" ");
                    sum=sum+a[c];
                }
                t=t/2;
                c++;
            }
            System.out.println(" - "+sum);
            
        }
    }
}
