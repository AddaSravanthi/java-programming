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

       /* int d =s.nextInt();

        for(int j = 0; j < d; j++)
        {*/
            int t = a[n-1];
            for(int i = n-2; i >=0; i--)
            {
                a[i + 1] = a[i];
            }
            a[0] = t;
        

        for(int k : a)
        {
            System.out.print(k + " ");
        }
    }
}