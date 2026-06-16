import java.util.Scanner;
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

        int d =s.nextInt();

        for(int j = 0; j < d; j++)
        {
            int t = a[0];
            for(int i = 1; i < n; i++)
            {
                a[i - 1] = a[i];
            }
            a[n - 1] = t;
        }

        for(int k : a)
        {
            System.out.print(k + " ");
        }
    }
}