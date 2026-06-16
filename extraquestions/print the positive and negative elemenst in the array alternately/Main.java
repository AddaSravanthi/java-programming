// print the positive and negative elemenst in the array alternately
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

        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        // Step 1: Separate positives and negatives
        for(int i = 0; i < n; i++)
        {
            if(a[i] > 0)
                pos.add(a[i]);
            else
                neg.add(a[i]);
        }

        // Step 2: Print alternately (start with positive)
        int i = 0, j = 0;

        while(i < pos.size() && j < neg.size())
        {
            System.out.print(pos.get(i++) + " ");
            System.out.print(neg.get(j++) + " ");
        }

        // Step 3: Print remaining elements
        while(i < pos.size())
        {
            System.out.print(pos.get(i++) + " ");
        }

        while(j < neg.size())
        {
            System.out.print(neg.get(j++) + " ");
        }
    }
}