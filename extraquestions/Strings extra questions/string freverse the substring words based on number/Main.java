/*Write a program to print the string value in reverse order based on the given input.


Constraints:
Input 1: The first line of the input consists of a sentence.

Input 2: The second line of input consists of an integer value.

Output: Print the string in reverse order based on the integer value. 


Example:
Input 1: DON'T WASTE TIME IT'S VALUABLE

Input 2: 4

Output: 'NOD SAWT ITET TIEM AVS' BAUL EL

 

Input 1: ABCDEFGHIJKLMNOPQRSTUVWXYZ

Input 2: 3

Output:   CBA FED IHG LKJ ONM RQP UTS XWV ZY

 


Explanation:
NA */
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int n = sc.nextInt();

        s = s.replace(" ", "");

        for(int i = 0; i < s.length(); i = i + n)
        {
            String part = "";

            for(int j = i; j < i + n && j < s.length(); j++)
            {
                part = s.charAt(j)+part;
            }

            // Reverse the group
            /*for(int j = part.length() - 1; j >= 0; j--)
            {
                System.out.print(part.charAt(j));
            }*/
            System.out.print(part);
            System.out.print(" ");
        }
    }
}