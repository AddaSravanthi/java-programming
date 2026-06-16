import java.util.Scanner;
class Main
{
    static int nonfib(int n)
    {
        int a=0,b=1,c=0;
        int count = 0;   
        
        for(int i=1;;i++)   
        {
            while(c<i)
            {
                
                a=b;
                b=c;
                c=a+b;
            }
            if(c!=i)
            {
                count++;
            }
            if(count == n)
                return i;
        }
    }
    
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        
        int x=n*(n+1)/2;
        int a[]=new int[x];   
        
        for(int i=0;i<x;i++)  
        {
            a[i]=nonfib(i+1);   
        }
        
        
        for(int i=0;i<n;i++)
        {
            int k=i;
            for(int j=0;j<=i;j++)   
            {
                System.out.print(a[k]+" ");
                k=k+(n-j-1);
            }
            System.out.println();   
        }
    }
}