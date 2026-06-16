// sub array whose sum equal to key value and consits more than 1 elemnt
/*import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<=0)
        {
            System.out.println("Invalid Input");
        }
        else
        {
            int p=0;
            int[] a=new int[n];
            for(int i=0;i<n;i++)
            {
                a[i]=sc.nextInt();
            }
            int k=sc.nextInt();
            for(int i=0;i<n;i++)
            {
                for(int j=i;j<n;j++)
                {
                    int sum=0;
                    int c=0;
                    for(int r=i;r<=j;r++)
                    {
                        sum+=a[r];
                        c++;
                    }
                    
                    if(sum==k &&c>=2)
                    {
                        for(int r=i;r<=j;r++)
                        {
                        System.out.print(a[r]+" ");
                        }
                        p++;
                         System.out.println();
                    }
                   
                }
            }
            if(p==0)
            {
                System.out.println("No Sub Arrays Found");
            }
        }
    }
}*/
// sum of any elemnts is equal to value(subsequence)
import java.util.*;
class Main
{
public static void main(String[]args)
{
    //Write your Code Here
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    if(n<=0)
    {
        System.out.println("Invalid Input");
    }
    else
    {
        int[] a=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        int p=0;
        int v=(int)Math.pow(2,n)-1;
        for(int i=1;i<=v;i++)
        {
            int temp=i;
            int c=0;
            int sum=0;
            while(temp!=0)
            {
                int r=temp%2;
                if(r==1)
                {
                    sum+=a[c];
                }
                c++;
                temp/=2;
            }
            if(sum==k)
            {
            p++;
            temp=i;
            c=0;
            while(temp!=0)
            {
                int r=temp%2;
                if(r==1)
                {
                    System.out.print(a[c]+" ");
                }
                c++;
                temp/=2;
               
            }
             System.out.println();
            }
        }
        if(p==0)
        {
            System.out.println("No Possibilites Available.");
        }
        
    }
}
}

