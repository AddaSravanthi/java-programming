/*Write a program to convert the given integer number into Roman number?

Roman numerals are formed by converting each decimal place value (thousands, hundreds, tens, ones) from highest to lowest and combining them.

Roman numerals are represented using seven different symbols:

Symbol	Value
I	1
V	5
X	10
L	50
C	100
D	500
M	1000
Rule 1: Use largest possible value

             If the number does not start with 4 or 9:

Pick the largest Roman symbol less than or equal to the number

Add it to the result

Subtract its value

Repeat

Rule 2: Special cases (Subtractice notation)

           If the number starts with 4 or 9, use subtraction:

4 = IV (1 before 5)

9 = IX (1 before 10)

40 = XL

90 = XC

400 = CD

900 = CM

Rule 3: Repetition rules

Symbols I, X, C, M can repeat at most 3 times

Symbols V, L, D cannot be repeated

Instead of repeating 4 times, use subtractive form (e.g., IV instead of IIII)

Input    :    First line of input consists of an integer

Output  :   Print the roman number


Constraints:
if the input is zero print "Invalid Input"

if the number is negative convert it into positive and then evauate

 


Example:
Input 1 :  2769

Output 1:  MMDCCLXIX

Input 2 :  -3427

Output 2:  MMMCDXXVII

Input 3 : 945

Output 3:  CMXLV

Input 4 :  69

Output 4:  LXIX


Explanation:
Input 1 :  2769

Output 1:  MMDCCLXIX

2000 = MM as 1000 (M) + 1000 (M)
  700 = DCC as 500 (D) + 100 (C) + 100 (C)
    60 = LX as 50 (L) + 10 (X)
      9 = IX as 1 (I) less of 10 (X)

Result: MMDCCLXIX

Input 2 :  -3427

Output 2:  MMMCDXXVII

3000 = MMM as 1000 (M) + 1000 (M) + 1000 (M)
  400 = CD as 100 (C) less of 500 (D)
    20 = XX as 10 (X) + 10 (X)
      7 = VII as 5 (V) + 1 (I) + 1 (I)

Result: MMMCDXXVII

Input 3 : 945

Output 3:  CMXLV

900 = CM as 100 (C) less of 1000 (M)
  40 = XL as 10 (X) less of 50 (L)
    5 = V as 5 (V)

Result: CMXLV

Input 4 :  69

Output 4:  LXIX

 50 = L as 50 (L)
 10 = X as 10 (X)
   9 = IX as 1 (I) less of 10 (X)

Result: LXIX
*/
import java.util.*;
class Main
{
    public static String m1(int num)
    {
        int[] values={1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String[] syb={"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        String result="";
        for(int i=0;i<values.length;i++)
        {
            while(num>=values[i])
            {
                result=result+syb[i];
                num=num-values[i];
            }
        }
        return result;
    }
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        int num1=Math.abs(sc.nextInt());
        if(num1==0)
        {
            System.out.print("Invalid Input");
        }
        else{
        System.out.print(m1(num1));
        }
    }
}



