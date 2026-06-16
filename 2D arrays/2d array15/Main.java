/*15.	Input: {{1,2,3},{4,5,6},{5,6,7}} output: {{1,2,3,6},{4,5,6,15},{5,6,7,18}} (Last value sum of row values)
*/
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
        int b[][]=new int[r][c+1];
        for(int i=0;i<r;i++)
        {
            int sum=0;
            for(int j=0;j<c;j++)
            {
                b[i][j]=a[i][j];
                sum=sum+a[i][j];
            }
            b[i][c]=sum;
        }
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c+1;j++)
            {
                System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }
        
    }
}