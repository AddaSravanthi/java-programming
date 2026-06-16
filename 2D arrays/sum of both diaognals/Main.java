/*7.	Find the Sum of the both the Diagonals individually in a 2D array?
Input : 4
             12 17 45 89
             34 18 72 60
             38 46 88 352
             66 67 69 68
Output : 186  
         273
*/
//2d array 1
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int r=s.nextInt();
        int a[][]=new int[r][r];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<r;j++)
            {
                a[i][j]=s.nextInt();
            }
        }
        int sum1=0,sum2=0;
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<r;j++)
            {
                    if(i==j)
                    {
                        sum1=sum1+a[i][j];
                    }
                    else if(i+j==r-1)
                    {
                        sum2=sum2+a[i][j];
                    }
            }
        }
        System.out.println(sum1);
        System.out.println(sum2);
    }
}