/*union of 2 arrays
//1 with using hashset
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        int m=s.nextInt();
        int b[]=new int[m];
        int d=0;
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        for(int i=0;i<m;i++)
        {
            b[i]=s.nextInt();
        }
        
        HashSet<Integer> set= new HashSet<>();
        for(int i=0;i<n;i++)
        {
            set.add(a[i]);
        }
        for(int i=0;i<m;i++)
        {
            set.add(b[i]);
        }
        for(int i: set)
        {
            System.out.print(i+" ");
        }
        
    }
}*/
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();
        int a[] = new int[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = s.nextInt();
        }

        int m = s.nextInt();
        int b[] = new int[m];

        for(int i = 0; i < m; i++)
        {
            b[i] = s.nextInt();
        }

        int c[] = new int[n + m];
        int d = 0;

        for(int i = 0; i < n; i++)
        {
            c[d++] = a[i];
        }

        for(int i = 0; i < m; i++)
        {
            boolean found = false;

            for(int j = 0; j < n; j++)
            {
                if(b[i] == a[j])
                {
                    found = true;
                    break;
                }
            }

            if(found==false)
            {
                c[d++] = b[i];
            }
        }

        for(int i = 0; i < d; i++)
        {
            System.out.print(c[i] + " ");
        }
    }
}
