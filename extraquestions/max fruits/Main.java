/*import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid Input");
            return;
        }
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int t = 0; 

        for (int i = 0; i < n; i++) {
            HashSet<Integer> set = new HashSet<>();
            int count = 0;

            for (int j = i; j < n; j++) {
                set.add(a[j]);

                if (set.size() > 2)
                    break;

                count++;
            }

            t = Math.max(t, count);
        }

        System.out.println(t);
    }
}*/
/*import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                HashSet<Integer> al=new HashSet<>();
               for(int k=i;k<=j;k++)
               {
                   al.add(a[k]);
               }
               if(al.size()==2)
               {
                   for(int k=i;k<=j;k++)
                   {
                       System.out.print(a[k]+" ");
                   }
                   System.out.println();
               }
               
            }

        }
    }
}*/
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        int max = 0;

        // Try all subarrays
        for(int i = 0; i < n; i++)
        {
            HashSet<Integer> set = new HashSet<>();

            for(int j = i; j < n; j++)
            {
                set.add(a[j]);

                if(set.size() > 2)
                {
                    break; // stop if more than 2 types
                }

                max = Math.max(max, j - i + 1);
            }
        }

        System.out.println(max);
    }
}