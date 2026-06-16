/*Write a program to check weather the given Number is valid pattern lock or not.

 


Constraints:
Input             :   Frist 9 lines consists the Numbers in lock Pattern (3*3 Matrix)

                          10th line of input consists of one value which represents phone lock pattern.

Output          :   Print valid if the pattern lock matches else print not valid.

Constraints  :   Given Value input must consists of only 5 characters.If not print "Invalid Input".

                          The given Value consists of only numeric characters(1-9).

                          For better understanding have a look on following image.



Example:
Input1     :   1

                    2

                    3

                    4

                    5

                    6

                    7

                    8

                    9

                    "74153"

Output1  :   valid 

 

Input 2     :  1

                    2

                    3

                    4

                    5

                    6

                    7

                    8

                    9

                    "12379"

Output 2  :  Not valid


Explanation:
Input1       : 1

                    2

                    3

                    4

                    5

                    6

                    7

                    8

                    9

                    "74153"

Output1        :   Valid 

Explanation   :

   

Hence the given string forms valid pattern lock.

 

Input 2     :  1

                    2

                    3

                    4

                    5

                    6

                    7

                    8

                    9

                    "12376"*/
                    import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        for(int i=0;i<9;i++)
        {
            sc.nextInt();
        }

        String s = sc.next();

        if(s.length() != 5)
        {
            System.out.print("Invalid Input");
            return;
        }

        boolean visit[] = new boolean[10];

        visit[s.charAt(0)-'0'] = true;

        for(int i=1;i<s.length();i++)
        {
            int a = s.charAt(i-1)-'0';
            int b = s.charAt(i)-'0';

            if((a==1 && b==3 || a==3 && b==1) && !visit[2])
            {
                System.out.print("Not valid");
                return;
            }

            if((a==1 && b==7 || a==7 && b==1) && !visit[4])
            {
                System.out.print("Not valid");
                return;
            }

            if((a==3 && b==9 || a==9 && b==3) && !visit[6])
            {
                System.out.print("Not valid");
                return;
            }

            if((a==7 && b==9 || a==9 && b==7) && !visit[8])
            {
                System.out.print("Not valid");
                return;
            }

            if((a==1 && b==9 || a==9 && b==1 ||
                a==3 && b==7 || a==7 && b==3 ||
                a==2 && b==8 || a==8 && b==2 ||
                a==4 && b==6 || a==6 && b==4)
                && !visit[5])
            {
                System.out.print("Not valid");
                return;
            }

            visit[b] = true;
        }

        System.out.print("valid");
    }
}