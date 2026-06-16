/*Neo has a complex matrix script. The matrix script is a NxM  grid of strings. It consists of alphanumeric characters and symbols (!,@,#,$,%,.,&).

To decode the script, Neo needs to read each column and select only the alphanumeric characters and connect them. Neo reads the column from top to bottom and starts reading from the leftmost column.

If there are symbols or spaces between two alphanumeric characters of the decoded script, then Neo replaces them with a single space '' for better readability.

Alphanumeric characters consist of: [A-Z, a-z, and 0-9].


Constraints:
Input Format : The first line contains space-separated integers  (rows) and  (columns) respectively.

                          The next  lines contain the row elements of the matrix script.

 

Output Format : Print the decoded matrix script.


Example:
 Input : 7 3

             T   s   i

             h  %  x

             i   !   #

             s  M  >

             $  a   .

             #   t  %    

             i    r    !

 

Output : This is Matrix#>.%!


Explanation:
 Input : 7 3

             T   s   i

             h  %  x

             i   !   #

             s  M  >

             $  a   .

             #   t  %    

             i    r    !

 

Output : This is Matrix#>.%!

 

Explanation :

The decoded script is:

This$#is% Matrix#  %!
 Neo replaces the symbols or spaces between two alphanumeric characters with a single space   ' ' for better readability.

So, the final decoded script is:This is Matrix#  %!*/

import java.util.*;

class Main
{
    static boolean isAlphaNum(char ch)
    {
        if((ch >= 'a' && ch <= 'z') ||
           (ch >= 'A' && ch <= 'Z') ||
           (ch >= '0' && ch <= '9'))
        {
            return true;
        }

        return false;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        // Taking matrix input with spaces
        char a[][] = new char[n][m];

        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < m; j++)
            {
                a[i][j] = sc.next().charAt(0);
            }
        }

        String s = "";

        // Read column wise
        for(int j = 0; j < m; j++)
        {
            for(int i = 0; i < n; i++)
            {
                s = s + a[i][j];
            }
        }

        String ans = "";

        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);

            if(isAlphaNum(ch))
            {
                ans = ans + ch;
            }
            else
            {
                int j = i;

                // skip all symbols together
                while(j < s.length() && !isAlphaNum(s.charAt(j)))
                {
                    j++;
                }

                // replace symbols between letters with one space
                if(i > 0 && j < s.length() &&
                   isAlphaNum(s.charAt(i-1)) &&
                   isAlphaNum(s.charAt(j)))
                {
                    ans = ans + " ";
                }
                else
                {
                    while(i < j)
                    {
                        ans = ans + s.charAt(i);
                        i++;
                    }

                    i--;
                }

                i = j - 1;
            }
        }

        System.out.println(ans);
    }
}