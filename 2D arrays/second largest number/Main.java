/*3.	Find second largest number from 2D-array.
Input : 3
             12 38 5
             17 98 69
             34 45 60

Output : 69*/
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
        int m1=Integer.MIN_VALUE;
        int m2=m1;
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                int k=a[i][j];
                if(k>m1)
                {
                    m2=m1;
                    m1=k;
                }
                if(k>m2 && k<m1)
                {
                    m2=k;
                }
            }
        }
        System.out.print(m2);
    }
}
