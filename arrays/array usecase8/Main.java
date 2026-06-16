import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String m=s.next();
        int n=m.length();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n-i;j++)
            {
                System.out.print(m.charAt(j));
            }
            System.out.println();
        }
    }
}
/*import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        char[] a = new char[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.next().charAt(0);
        }

        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n - i; j++)
            {
                System.out.print(a[j]+"");
            }

            
            
                for(int j = 0; j < 2*i - 1; j++)
                {
                    System.out.print(" ");
                }
            

            for(int j = n - i - 1; j >= 0; j--)
            {
                if(j==n-1)
                {
                    continue;
                }
                System.out.print(a[j]+"");
            }

            System.out.println();
        }
        for(int i = n - 2; i >= 0; i--)
        {
            for(int j = 0; j < n - i; j++)
            {
                System.out.print(a[j]+"");
            }

            //if(i > 0)
           // {
                for(int j = 0; j < 2*i - 1; j++)
                {
                    System.out.print(" ");
                }
           // }

            for(int j = n - i - 1; j >= 0; j--)
            {
                if(j==n-1)
                {
                    continue;
                }
                System.out.print(a[j]+"");
            }

            System.out.println();
        }
    }
}*/