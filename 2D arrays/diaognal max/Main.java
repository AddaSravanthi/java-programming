/*6.	Find the logic to identify the biggest number in diagonal of a 2D array and replace with that value in a Diagonal places?

Input : 4
             12 17 45 89
             34 18 72 60
             38 46 88 352
             66 67 69 68

Output : 	88 17 45 89
                34 88 72 60
                38 46 88 352
               	 66 67 69 88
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
        int max=Integer.MIN_VALUE;
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<r;j++)
            {
                if(i==j)
                {
                    int k=a[i][j];
                    if(a[i][j]>max)
                    {
                        max=a[i][j];
                    }
                }
            }
        }
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<r;j++)
            {
                    if(i==j)
                    {
                        a[i][j]=max;
                    }
            }
        }
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<r;j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        
    }
}
