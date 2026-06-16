/* given array of integers nums and an integer target,return indices of the 2 numbers such that they add 
up to target.u may assume that each input would have exactly one solution, and u may not use the same 
element twice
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
                    System.out.print("{"+i+","+j+"} ");
                    
                }
            }
        }
    }
} 