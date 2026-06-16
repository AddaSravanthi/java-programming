//sum of any elements is equal to key value(subsequence);
/*import java.util.*;

class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        int total = (int)Math.pow(2, n);

        for(int i = 1; i < total; i++)
        {
            int sum = 0;

            for(int j = 0; j < n; j++)
            {
                int mask = (int)Math.pow(2, j);

                if((i & mask) != 0)
                {
                    sum += a[j];
                }
            }

            if(sum == k)
            {
                for(int j = 0; j < n; j++)
                {
                    int mask = (int)Math.pow(2, j);

                    if((i & mask) != 0)
                    {
                        System.out.print(a[j] + " ");
                    }
                }
                System.out.println();
            }
        }
    }
}*/
import java.util.*;
class Main
{
public static void main(String[]args)
{
    //Write your Code Here
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    if(n>0)
    {
        int[] ar = new int[n];
        for(int i=0;i<n;i++)
        {
            ar[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        int v = 0;
        for(int i=1;i<(int)Math.pow(2,n);i++)
        {
            int t = i;
            int ind = 0;
            int sum = 0;
            while(t>0)
            {
                int r = t%2;
                if(r==1)
                {
                    sum+=ar[ind];
                }
                ind++;
                t = t/2;
            }
            if(sum==k)
            {
                
                t = i;
                ind=0;
                while(t>0)
                {
                    int c = t%2;
                    if(c==1)
                    {
                        System.out.print(ar[ind]+" ");
                        v++;
                    }
                    ind++;
                    t = t/2;
                    
                }
                System.out.println();
            }
            
        }
        if(v==0)
        {
            System.out.print("No Possibilites Available.");
        }
    }
    else
    {
        System.out.print("Invalid Input");
    }
}
}