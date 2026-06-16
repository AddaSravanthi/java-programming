/*2.	Search for a number in 2D array.
Input : 4
            10 4 7 12 
             8 7 12 6 
             17 21 2 42
             11 34 58 7
             34
Output : Found
*/
//2d array 1
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int r=s.nextInt();
        int c=s.nextInt();
        int a[][]=new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                a[i][j]=s.nextInt();
            }
        }
        int t=s.nextInt();
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                if(a[i][j]==t)
                {
                    System.out.print("found");
                    break;
                }
            }
            
        }
       // System.out.print("not found");
    }
}