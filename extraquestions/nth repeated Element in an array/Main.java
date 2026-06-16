// nth repeated Element in an array
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if(n <= 0)
        {
            System.out.println("Invalid Array Size.");
            return;
        }

        int a[] = new int[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        if(k <= 0 || k > n)
        {
            System.out.println("Invalid Key Value.");
            return;
        }

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> repeated = new HashSet<>();

        int count = 0;

        for(int i = 0; i < n; i++)
        {
            if(seen.contains(a[i]) && !repeated.contains(a[i]))
            {
                count++;
                repeated.add(a[i]);

                if(count == k)
                {
                    System.out.println(a[i]);
                    return;
                }
            }
            else
            {
                seen.add(a[i]);
            }
        }

        System.out.println(k + "th Repeated Element is not present.");
    }
}