/*Write a program to find next prime for positive and previous prime for negative numbers in a given string.


Constraints:
Input             :   First line of input consists of one String.

Output          :   Print next prime for positive and previous prime for negative numbers in a given string.

Constraints  :  Print "NO NUMBERS" if string does not contain any digits.

                         If no after or before prime number is found for the number or if given number is zero, print "0".

 


Example:
Input 1    :    "happy012sri-5rama245navami0ugadi23"

Output 1 :     13 3 251 0 29

 

Input 2    :    "welcometocvcorp"

Output 2 :     NO NUMBERS

 

Input 3    :    "-2@143never-10give13up67@100"

Output 3 :     0 149 7 17 71 101

 

Input 4    :    "ph25ra-18pu5-34va20la35sa-27pr50"

Output 4 :     29 17 7 31 23 37 23 53

 
 

Explanation:
In given string that contains both characters and numbers.Your task is to extract the numbers from the string and convert them based on the following rules:
If the number is positive, find the next prime number.
If the number is negative, convert it into positive then find the before prime number.
Print the resulting prime numbers.
 
 
Input 1    :    "happy012sri-5rama245navami0ugadi23"

Output 1 :     13 3 251 0 29

Explanation : From the string "happy012sri-5rama245navami0ugadi23", we extract the numbers 012 (12), -5, 245, 0, and 23; for 12 (positive) the next prime is 13, for -5 (negative) the previous prime before 5 is 3, for 245 (positive) the next prime is 251, for 0 we print 0 as per constraint, and for 23 (positive) the next prime is 29, so the final output is 13 3 251 0 29.

 

Input 2    :    "welcometocvcorp"

Output 2 :     NO NUMBERS

Explanation : From the string "welcometocvcorp", no numeric digits are found, so according to the condition if the string does not contain any numbers we print "NO NUMBERS".

 

Input 3    :    "-2@143never-10give13up67@100"

Output 3 :     0 149 7 17 71 101

Explanation : From the string "-2@143never-10give13up67@100", we extract the numbers -2, 143, -10, 13, 67, 100; for -2 (negative) there is no prime before 2 so we print 0, for 143 (positive) the next prime after 143 is 149, for -10 (negative) the previous prime before 10 is 7, for 13 (positive) the next prime is 17, for 67 (positive) the next prime is 71, and for 100 (positive) the next prime is 101, so the final output is 0 149 7 17 71 101.

 

Input 4    :    "ph25ra-18pu5-34va20la35sa-27pr50"

Output 4 :     29 13 7 31 23 37 23 51

Explanation : From the string "ph25ra-18pu5-34va20la35sa-27pr50", we extract the numbers 25, -18, 5, -34, 20, 35, -27, 50; for 25 (positive) the next prime is 29, for -18 (negative) the previous prime before 18 is 13, for 5 (positive) the next prime is 7, for -34 (negative) the previous prime before 34 is 31, for 20 (positive) the next prime is 23, for 35 (positive) the next prime is 37, for -27 (negative) the previous prime before 27 is 23, and for 50 (positive) the next prime is 53, so the correct final output is 29 13 7 31 23 37 23 53.
*/import java.util.*;

class Main{

    static int nextPrime(int n)
    {
        for(int i=n+1; ;i++)
        {
            int fc=0;
            for(int j=1;j<=i;j++)
            {
                if(i%j==0)
                {
                    fc++;
                }
            }
            if(fc==2)
            {
                return i;
            }
        }
    }
    static int previousPrime(int n)
    {
        for(int i=n-1;i>=2;i--)
        {
            int fc=0;
            for(int j=1;j<=i;j++)
            {
                if(i%j==0)
                {
                    fc++;
                }
            }
            if(fc==2)
            {
                return i;
            }
        }
        return 0;
    }
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        String k = "";

        int count = 0;

        for(char ch : s.toCharArray())
        {

            if((ch >= '0' && ch <= '9') || (ch == '-' && k.isEmpty()))
            {
                k += ch;
            }
            else
            {

                if(!k.isEmpty() && !k.equals("-"))
                {

                    int n = Integer.parseInt(k);

                    if(count > 0)
                        System.out.print(" ");

                    if(n > 0)
                    {
                        System.out.print(nextPrime(n));
                    }
                    else if(n < 0)
                    {
                        System.out.print(previousPrime(Math.abs(n)));
                    }
                    else
                    {
                        System.out.print(0);
                    }

                    count++;
                }

                k = "";
            }
        }

        // last number check
        if(!k.isEmpty() && !k.equals("-"))
        {

            int n = Integer.parseInt(k);

            if(count > 0)
                System.out.print(" ");

            if(n > 0)
            {
                System.out.print(nextPrime(n));
            }
            else if(n < 0)
            {
                System.out.print(previousPrime(Math.abs(n)));
            }
            else
            {
                System.out.print(0);
            }

            count++;
        }

        if(count == 0)
        {
            System.out.print("NO NUMBERS");
        }
    }
}