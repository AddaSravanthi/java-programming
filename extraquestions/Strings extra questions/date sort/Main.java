/*Description:

Write a program to sort the given array of dates in according to the calender.


Constraints:
Input    :      First line of input consists of one String which represents dates that are separated by commas.   

Output :      Sort and print the dates according to the calender

Constraints : NA


Example:
Input 1 :       "19 august 2010,5 march 2020,3 january 2010"

Output 1 :    3 january 2010
                     19 august 2010
                      5 march 2020

Input 2:        10 march 2024,5 october 2019,3 march 2024,19 february 2024

Output 2 :    5 october 2019

                     19 february 2024

                      3 march 2024

                      10 march 2024


Explanation:
NA


*/
import java.util.*;

class Main
{
    static int month(String m)
    {
        if(m.equals("january")) return 1;
        if(m.equals("february")) return 2;
        if(m.equals("march")) return 3;
        if(m.equals("april")) return 4;
        if(m.equals("may")) return 5;
        if(m.equals("june")) return 6;
        if(m.equals("july")) return 7;
        if(m.equals("august")) return 8;
        if(m.equals("september")) return 9;
        if(m.equals("october")) return 10;
        if(m.equals("november")) return 11;

        return 12;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        String a[] = s.split(",");

        for(int i=0;i<a.length;i++)
        {
            for(int j=i+1;j<a.length;j++)
            {
                String x[] = a[i].trim().split(" ");
                String y[] = a[j].trim().split(" ");

                int d1 = Integer.parseInt(x[0]);
                int m1 = month(x[1]);
                int y1 = Integer.parseInt(x[2]);

                int d2 = Integer.parseInt(y[0]);
                int m2 = month(y[1]);
                int y2 = Integer.parseInt(y[2]);

                if(y1 > y2 || (y1 == y2 && m1 > m2) || (y1 == y2 && m1 == m2 && d1 > d2))
                {
                    String temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }

        for(int i=0;i<a.length;i++)
        {
            System.out.println(a[i].trim());
        }
    }
}