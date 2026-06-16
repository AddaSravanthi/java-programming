//sub array whose sum equals to key value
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
        int m=s.nextInt();
        int b=0;
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                int sum=0,c=0;
                for(int k=i;k<=j;k++)
                {
                    sum=sum+a[k];
                    c++;
                }
                if(sum==m && c>2)
                {
                    b++;
                    for(int k=i;k<=j;k++)
                    {
                        System.out.print(a[k]+" ");
                    }
                    System.out.println();
                }
                
            }
        }
        if(b==0)
        {
            System.out.print("No sub arrays found");
        }
        
        
    }
}