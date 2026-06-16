/*second largest element in an array */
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
        
        int max = a[0];
        int secondMax = a[0];
        
        for(int i = 0; i < n; i++)
        {
            if(a[i] > max)
            {
                secondMax = max;
                max = a[i];
            }
            if(a[i] > secondMax && a[i] != max)
            {
                secondMax = a[i];
            }
        }
        
        System.out.print(secondMax);
    }
}