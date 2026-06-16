/*write a program to print the pattern from the string?

Input : first line of input consists of a string

Output  :  print the pattern


Constraints:
No constraints


Example:
Input 1 : abcdefghijklmnopqrstuvwxyz

Output 1 : ab
                  cde
                  fghij
                  klmnopq
                  Remaining - rstuvwxyz

 

Input 2 : workhardinsilenceletssuccessmakethenoise

Output 2 : wo
                  rkh
                  ardin
                  silence
                  letssuccess
                  Remaining - makethenoise


Explanation:
Input 1 : abcdefghijklmnopqrstuvwxyz

Output 1 : ab
                  cde
                  fghij
                  klmnopq
                  Remaining - rstuvwxyz

Explanation:   

Split the string as group of prime numbers

The first group is 2 characters: "ab"

The second group is 3 characters: "cde"

The third group is 5 characters: "fghij"

The fourth group is 7 characters: "klmnopq"

The remaining characters are "rstuvwxyz"

Note: There are no 11 characters in the remaining string so print the reamining characters

 

Input 2 : workhardinsilenceletssuccessmakethenoise

Output 2 : wo
                  rkh
                  ardin
                  silence
                  letssuccess
                  Remaining - makethenoise

Explanation:

Split the string as group of prime number

The first group is 2 characters: "wo"

The second group is 3 characters: "rkh"

The third group is 5 characters: "ardin"

The fourth group is 7 characters: "silence"

The fifth group is 11 characters: "letssuccess"

The remaining characters are: "makethenoise"

Note :Next prime is 13 but there are no enough characters in the strings so print the reamining characters gave me coe in simple way in java*/
import java.util.*;

class Main
{
    static boolean isPrime(int n)
    {
        if(n < 2)
        {
            return false;
        }

        for(int i = 2; i < n; i++)
        {
            if(n % i == 0)
            {
                return false;
            }
        }

        return true;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int i = 0;
        int num = 2;

        while(i < s.length())
        {
            if(isPrime(num))
            {
                
                if(i + num <= s.length())
                {
                    System.out.println(s.substring(i, i + num));

                    i = i + num;
                }
                else
            {
                    System.out.println("Remaining - " + s.substring(i));
                    break;
                }
            }

            num++;
        }
    }
}