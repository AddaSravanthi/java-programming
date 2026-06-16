/*Write a program to find out the length of the longest string that can form with given 0's and 1's alternatively after rearranging the positions of any characters?

Input : String which have only 0's and 1's

Output : print the length of the longest string that can form with 0's and 1's after rearranging the characters


Constraints:
String consists of Only 0's and 1's 


Example:
Input 1 : 1101101

Output 1 : 5

Input 2 : 11101000

Output 2 : 8

Input 3 : 110

Output 3 :  3

Input 4 : 0000

Output 4 : 1


Explanation:
Input 1 : 1101101

Output 1 : 5

Explanation : After rearranging the characters in the string we can form "10101" this string which has alternative one's and zeroes so that length of this string is 5.

Input 2 : 11101000

Output 2 : 8

Explanation :  After rearranging the characters in the string we can form "10101010" this string which has alternative one's and zeroes so that length of this string is 8.

Input 3 : 110

Output 3 :  3

Explanation : After rearranging the characters in the string we can form "101" this string which has alternative one's and zeroes so that length of this string is 3.

Input 4 : 0000

Output 4 : 1

Explanation : After rearranging the characters in the string we can form  "0" this string which has alternative one's and zeroes but here no ones are there so that length of this string is 1.*/
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int zero = 0;
        int one = 0;

        // Count 0's and 1's
        for(int i = 0; i < s.length(); i++)
        {
            if(s.charAt(i) == '0')
            {
                zero++;
            }
            else
            {
                one++;
            }
        }

        int ans;

        // If both counts are same
        if(zero == one)
        {
            ans = zero + one;
        }
        else
        {
            int min;

            if(zero < one)
            {
                min = zero;
            }
            else
            {
                min = one;
            }

            ans = (2 * min) + 1;
        }

        System.out.println(ans);
    }
}