//pythagoren triplet
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        //Write your code here.
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        if(n>=5)
        {
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int c=0;
        for(int i=0;i<n;i++)
        {
            for(int j=i+2;j<n;j++)
            {
                int x=(a[i]*a[i]+(a[i+1]*a[i+1]));
                int y=a[j]*a[j];
                //System.out.println(x+" "+y);
                if(x==y)
                {
                    c++;
                    System.out.print(a[i]+"*"+a[i]+" + "+a[i+1]+"*"+a[i+1]+" = "+a[j]+"*"+a[j]);
                }
                
            }
        }
        if(c==0)
        {
            System.out.println("-1");
        }
        }
        else
        {
            System.out.println("Invalid Array Size");
        }
    }
    
}
