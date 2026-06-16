// subarray of size 'k' which has the maximum sum in the array
/*import java.util.Scanner;
class Main
{
    public static void  main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        int m=s.nextInt(); // m = K
        
        int max=Integer.MIN_VALUE;
        int x=0, y=0; // to store subarray indices
        
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                int sum=0;
                
                if(j - i + 1 == m)   // ✅ only size K
                {
                    for(int k=i;k<=j;k++)
                    {
                        sum=sum+a[k];
                    }
                    
                    if(sum > max)   // ✅ correct condition
                    {
                        max=sum;
                        x=i;
                        y=j;
                    }
                }
            }
        }

        // print result
        for(int i=x;i<=y;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}*/
// sub array of size k which has the maximum sum in an array
import java.util.Scanner;
class Main
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
       
        for(int i=0; i<n; i++)
        {
            a[i]=sc.nextInt();
        }
        int max=Integer.MIN_VALUE;
        int s=0;
        int e=0;
        boolean d=false;
         int key=sc.nextInt();
        for(int i=0; i<n; i++)
        {
            for(int j=i; j<n; j++)
            {
                int sum=0;
                int c=0;
                for(int k=i; k<=j; k++)
                {
                    sum+=a[k];
                    c++;
                    
                }
                if(c==key)
                {
                    if(sum>max)
                    {
                        d=true;
                        s=i;
                        e=j;
                        max=sum;
                    }
                }
            }
        }
        if(d==false)
        {
            System.out.print("no sub arrays found");
        }
        else
        {
        for(int i=s; i<=e; i++)
        {
            System.out.print(a[i]+" ");
        }
        }
    
    }
}