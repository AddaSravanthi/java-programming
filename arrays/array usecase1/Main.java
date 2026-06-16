/*1.	Reverse the given array and print. (Not just print, reverse array elements)
Ex:- input:-{ 11 34 67}
	Output:- { 76 43 11}
*/
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }
        /*int b[]=new int [n];
        for(int i=0;i<n;i++)
        {
            int num = a[i];
            int rev = 0;

            while(num != 0)
            {
                int r = num % 10;
                rev = rev * 10 + r;
                num = num / 10;
            }
            b[i]=rev;
        }
        for(int i=n-1;i>=0;i--)
        {
            System.out.print(b[i]+" ");
        }*/

        for(int i = n - 1; i >= 0; i--)
        {
            int num = a[i];
            int rev = 0;

            while(num != 0)
            {
                int r = num % 10;
                rev = rev * 10 + r;
                num = num / 10;
            }

            System.out.print(rev + " ");
        }
    }
}