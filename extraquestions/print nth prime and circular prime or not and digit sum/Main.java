/*Write a Program to Print the Nth Prime Number along with it you need to check whether the Nth prime is Circular prime or not, if it is Circular Prime Print "Circular Prime" or else Print the Sum of the Digits and keep repeating the digits sum until it becomes a single Digit Number and then Print that single digit in output.


Constraints:
Input:               First line of the input Consists of One Integer Value.

Output:            Print the Nth Prime Number 

                         Check if its a Circular Prime then Print "Circular Prime"

                         If not, calculates the sum of digits until a single digit is left

Constraints:    Given Input Must be Positive Number or else Print "Invalid Input".


Example:
Input 1:        6

Output 1:     13

                      Circular Prime

 

Input 2:        13

Output 2:     41

                     Not a Circular Prime

                     5

 

Input 3:        59

Output 3:     277

                     Not a Circular Prime

                     16

                      7


Explanation:
Input 1:        6

Output 1:     13

                      Circular Prime

Explanation:  6th Prime Number is 13

                        Circular prime -> A circular prime is a prime number where all rotations of its digits are also prime. so for 13 -> 13 and 31 all are prime so 13 is a Circular Prime

 

Input 2:        13

Output 2:     41

                     Not a Circular Prime

                     5

Explanation:  13th Prime Number is 41

                        Circular prime -> A circular prime is a prime number where all rotations of its digits are also prime. so for 41 -> 41 and 14 Here 14 is not a Prime Number so 41 is Not a Circular Prime So here we need to print the Sum of Digits -> 41 => 1+4 = 5

 

Input 3:        59

Output 3:     277

                     Not a Circular Prime

                     16

                      7

Explanation:  59th Prime Number is 277

                        Circular prime -> A circular prime is a prime number where all rotations of its digits are also prime. so for 277 -> 277, 727 and 772 Here 772 is not a Prime Number so 277 is Not a Circular Prime So here we need to print the Sum of Digits -> 277 => 7+7+2 = 16, 16 => 6+1 = 7

 


*/
import java.util.*;
class Main
{
    static boolean isprime(int n)
    {
        int f=0;
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                f++;
            }
        }
        if(f==2)
        {
            return true;
        }
        else{
            return false;
        }
    }
    static boolean iscircular(int n)
    {
        int c=0;
        int t=n;
        while(t!=0)
        {
            c++;
            t=t/10;
        }
        boolean b=true;
        for(int i=1;i<=c;i++)
        {
            if(!isprime(n))
            {
                b=false;
            }
            n=n%10*(int)Math.pow(10,c-1)+n/10;
        }
        if(b)
        {
            return true;
        }
        else{
            return false;
        }
    }
    static int digitSum(int n)
{
    while(n >= 10)
    {
        int sum = 0;

        while(n > 0)
        {
            sum += n % 10;
            n /= 10;
        }

        n = sum;
    }

    return n;
}
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int c=0;
        for(int i=1; ;i++)
        {
            int f=0;
            for(int j=1;j<=i;j++)
            {
                if(i%j==0)
                {
                    f++;
                }
            }
            if(f==2)
            {
                c++;
            }
            if(c==n)
            {
                System.out.println(i);
                if(iscircular(i))
                {
                    System.out.println("Circular prime");
                }
                else{
                    System.out.println(digitSum(i));
                }
                break;
            }
        }
    }
}