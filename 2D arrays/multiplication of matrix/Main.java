/*Write a Program to print the Multiplication matrix of a given two arrays?
*/
//2d array 1
/*Write a Program to print the Multiplication matrix of a given two arrays?


Constraints:
Input:             First Line of Input consists of Integer Value of no of Rows - 'R1' of Array 1.

                       Second Line of Input consists of Integer Value of no of Columns - 'C1' of Array 1.

                       Third Line consists of Integer Array Elements of Array 1.

                       Fourth Line of Input consists of Integer Value of no of Rows - 'R2' of Array 2.

                       Fifth Line of Input consists of Integer Value of no of Columns - 'C2' of Array 2.

                       Sixth Line consists of Integer Array Elements of Array 2.

                        Given Column1 of array1 and row2 of array2 must be same else print "Invalid Inputs".

Output:          Print Multiplication of two array elements.


Example:
input 1 :

                      2

                     3

                     1 2 3 

                     4 5 6

                     3

                     2

                     1 2

                     2 3

                     4 5

output 1 :

                     17 23

                     38 53
input 2 :

                      2

                      2

                      4 5

                      4 5

                      3

                      3

                      1 2 3

                      4 5 6

                      7 8 4

output 2 :

                     Invalid Inputs


Explanation:
To multiply two matrixes they should consists of no of rows in array1 must be equal to columns of array2.


*/
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int r1=s.nextInt();
        int c1=s.nextInt();
        int a[][]=new int[r1][c1];
        for(int i=0;i<r1;i++)
        {
            for(int j=0;j<c1;j++)
            {
                a[i][j]=s.nextInt();
            }
        }
        int r2=s.nextInt();
        int c2=s.nextInt();
        int b[][]=new int[r2][c2];
        for(int i=0;i<r2;i++)
        {
            for(int j=0;j<c2;j++)
            {
                b[i][j]=s.nextInt();
            }
        }
        if(c1==r2)
        {
            for(int i=0;i<r1;i++)
            {
                for(int j=0;j<c2;j++)
                {
                    int z=0;
                    for(int k=0;k<c1;k++)
                    {
                        z=z+a[i][k]*b[k][j];
                    }
                    System.out.print(z+" ");
                }
                System.out.println();
            }
        }
        
    }
}