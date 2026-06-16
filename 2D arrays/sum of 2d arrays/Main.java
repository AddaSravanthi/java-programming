/*4.	Write a Program to print the sum of the numbers in a 2D Array?
Input : 2
             4
            10 20 40 30
            60 50 70 80

Output : 360
int sum = 0;
            for(int i=0;i<r;i++){
		        for(int j=0;j<c;j++)
		           sum += z[i][j];
            }
            System.out.println(sum);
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
        int sum=0;
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                sum=sum+a[i][j];
            }
        }
        System.out.println(sum);
    }
}