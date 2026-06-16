/*Description:
Given a binary array nums and an integer k, find the maximum number of consecutive 1s you can get by flipping at most k zeros.


Constraints:
Input             :  First line of input consists of one integer value represents array  size

Second line of input consists of few integer values (0,1)

Third line of input consists of one integer value K                        

Output          :  Return the maximum number of consecutive 1s you can get by flipping at most k zeros.

Constraints  : NA


Example:
Input 1      :   11

                       1 1 1 0 0 0 1 1 1 1 0

                        2

Output 1   :    6

Input 2      :    19

                        0 0 1 1 0 0 1 1 1 0 1 1 0 0 0 1 1 1 1

                        3

Output 2   :     10

 

 


Explanation:
Input 1      :    11

                       1 1 1 0 0 0 1 1 1 1 0

                       2

Output 1   :    6

Explanation :  

We are allowed to flip at most 2 zeros into ones.
Our goal is to find the longest stretch of consecutive 1s we can get after making those flips.

Let’s look at the array step by step:

The array has a sequence of three 1s at the start:
[1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0]

Then, we have three consecutive zeros (at positions 3, 4, and 5).
Since we can only flip two of them (k = 2), we must choose the best two to flip in a way that connects the longest run of 1s.

If we flip the two zeros at indices 5 and 10, the array looks like as follows

Original : [1,1,1,0,0,0,1,1,1,1,0]

Flipper  : [1,1,1,0,0,1,1,1,1,1,1]

Now, if we look at this updated array:
[1,1,1,0,0,1,1,1,1,1,1]

The longest sequence of 1s is 6 (from index 5 to index 10):
[1,1,1,1,1,1]*/
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a[] = new int[n];

        for(int i=0;i<n;i++)
        {
            a[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        int max = 0;

        for(int i=0;i<n;i++)
        {
            int zero = 0;
            int count = 0;

            for(int j=i;j<n;j++)
            {
                if(a[j] == 0)
                {
                    zero++;
                }

                if(zero > k)
                {
                    break;
                }

                count++;

                if(count > max)
                {
                    max = count;
                }
            }
        }

        System.out.print(max);
    }
}