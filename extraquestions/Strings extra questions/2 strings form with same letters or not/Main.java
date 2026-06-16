/*Write a program to check if the given two Strings are formed with same characters or not?

Note:    String Lengths can differ but characters should match?


Constraints:
Input :                First line consists of one string value.

                           Second line consists of one string value.

Output :             Print "Yes" if two strings are formed with same characters, else print "No".

Constraints :      Given Two Strings must contain only Alphabets, else print "Invalid Inputs".


Example:
Input 1 :          sairam

                        sarmi

Output 1 :       Yes

 

Input 2 :          taNK

                         kAnT       

Output 2 :       Yes

 

Input 3 :           kiran

                         karan

Outpu 3 :         No

 

Input 4 :           see

                         se

Outpu 4 :         Yes

 

Input 5 :           see

                         seeeee

Outpu 5 :         Yes


Explanation:
Input 1 :             sairam

                           sarmi

Output 1 :          Yes

Explanation :     Both Strings are formed with same Charaters i.e., s,a,r,m,i

                           So, Our Output is Yes

Input 2 :             taNK

                           kAnT 

Output 2 :          Yes

Explanation :     Both Strings are formed with same characters i.e., t,a,n,k

                           So, Our Output is Yes

Input 3 :             kiran

                           karan

Output 3 :          No

Explanation :    Here, two strings are not formed with same characters, the different character is " i "

                          So Our Output is No

 

Input 4 :           see

                         se

Outpu 4 :         Yes

Explanation :     Both Strings are formed with same characters i.e., s, e

                           So, Our Output is Yes

 

Input 5 :           see

                         seeeee

Outpu 5 :         Yes

Explanation :     Both Strings are formed with same characters i.e., s, e

                           So, Our Output is Yes*/
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine().toLowerCase();
        String s2 = sc.nextLine().toLowerCase();

        for(int i=0;i<s1.length();i++)
        {
            char ch = s1.charAt(i);

            if(!(ch>='a' && ch<='z'))
            {
                System.out.print("Invalid Inputs");
                return;
            }
        }

        for(int i=0;i<s2.length();i++)
        {
            char ch = s2.charAt(i);

            if(!(ch>='a' && ch<='z'))
            {
                System.out.print("Invalid Inputs");
                return;
            }
        }

        for(int i=0;i<s1.length();i++)
        {
            char ch = s1.charAt(i);

            if(!s2.contains(ch+""))
            {
                System.out.print("No");
                return;
            }
        }

        for(int i=0;i<s2.length();i++)
        {
            char ch = s2.charAt(i);

            if(!s1.contains(ch+""))
            {
                System.out.print("No");
                return;
            }
        }

        System.out.print("Yes");
    }
}