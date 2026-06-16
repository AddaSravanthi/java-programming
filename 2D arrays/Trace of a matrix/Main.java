/*14.	Write a Program to print the Trace of a Matrix of a Given 2D array
Input : 3
            1 2 3
            4 5 6
            7 8 9

Output : 1+5+9 =15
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
        int sum=0,d=0;
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                if(i==j)
                {
                    d++;
                    if(d==1)
                    {
                        System.out.print(a[i][j]);
                    }
                    else{
                        System.out.print("+"+a[i][j]);
                    }
                    sum=sum+a[i][j];
                }
            }
        }
        System.out.print("="+sum);
    }
}