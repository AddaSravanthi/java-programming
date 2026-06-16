/*12.	Find all possible sets of the sum of any two elements in an array is equal to the given key value(Sum Value)?	
Ex: Input: 6 , {4,6,18,10,14,2} ,20	 output: {6,14},{18,2}.
*/
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        
        int n = s.nextInt();
        int a[] = new int[n];
        
        for(int i=0;i<n;i++)
        {
            a[i] = s.nextInt();
        }
        
        int key = s.nextInt();
        
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(a[i] + a[j] == key)
                {
                    System.out.print("{"+a[i]+","+a[j]+"} ");
                }
            }
        }
    }
} 