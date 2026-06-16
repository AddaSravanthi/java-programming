//keith number
/*import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int t=n;
        int c=0;
        while(t!=0)
        {
            c++;
            t=t/10;
        }
        int a[]=new int[50];
        t=n;
        for(int i=c-1;i>=0;i--)
        {
            a[i]=t%10;
            t=t/10;
        }
        int i=c;
         while(true)
        {
            int sum = 0;

            for(int j = i-c; j < i; j++)
            {
                sum = sum + a[j];
            }

            if(sum == n)
            {
                System.out.println("Keith Number");
                break;
            }

            if(sum > n)
            {
                System.out.println("Not Keith Number");
                break;
            }

            a[i] = sum;
            i++;
        }
        
    }
}*/
// keith number
import java.util.*;
class Main
{
    static int len(int n)
    {
        int c=0;
        while(n>0)
        {
            c++;
            n/=10;
        }
        return c;
    }
    public static void main(String args[])
    {
        //write your code here.
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<10)
        System.out.println("Invalid Input");
        else
        {
            int c=len(n);
            int a[]=new int[c];
            int t=n;
            for(int i=c-1;i>=0;i--)
            {
                a[i]=n%10;
                n/=10;
            }
            int sum=0;
            //System.out.println(Arrays.toString(a));
            while(sum<t)
            {
                sum=0;
                //System.out.println(Arrays.toString(a));
                for(int i=0;i<c;i++)
                {
                    sum+=a[i];
                    if(i<c-1)
                    a[i]=a[i+1];
                }
                System.out.println(sum);
                a[c-1]=sum;
            }
            if(sum==t)
            {
                System.out.println("Keith Number");
            }
            else
            System.out.println("Not a Keith Number");
        }
    }
}