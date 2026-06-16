/*Write a program to count occurrence of all words in a sentence and print the counts for each word in a decreasing order with respect to word?

Note : If the same word has same count you should print those words in alphabetical order.


Constraints:
Input :                 First line input consists one String value

Output :              Print all the words with counts in decreasing order.

Constraints :       NA


Example:
Input 1 :          the cups on the table are clean you can use the cups if you need

Output 1 :

the - 3
cups - 2
you - 2
are - 1
can - 1
clean - 1
if - 1
need - 1
on - 1
table - 1
use - 1

 

Input 1 :          do not trouble the trouble if you trouble the trouble the trouble will troubles you i am not the trouble i am the truth

Output 1 :

trouble - 6
the - 5
am - 2
i - 2
not - 2
you - 2
do - 1
if - 1
troubles - 1
truth - 1
will - 1


Explanation:
NA*/import java.util.*;

public class Main
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

		String a = sc.nextLine();

		String n[] = a.split(" ");

		String w[] = new String[n.length];

		int c[] = new int[n.length];

		int k = 0;

		for(int i=0;i<n.length;i++)
		{
		    int count = 0;

		    for(int j=0;j<n.length;j++)
		    {
		        if(n[i].equalsIgnoreCase(n[j]))
		            count++;
		    }

		    int s = 0;

		    for(int j=i;j>=0;j--)
		    {
                if(n[i].equalsIgnoreCase(n[j]))	
                    s++;
		    }

		    if(s == 1)
		    {
		        c[k] = count;
		        w[k] = n[i];
		        k++;
		    }
		}

		// sorting
		for(int i=0;i<k;i++)
		{
		    for(int j=i+1;j<k;j++)
		    {
		        if(c[i] < c[j] || (c[i] == c[j] && w[i].compareToIgnoreCase(w[j]) > 0))
		        {
		            int t = c[j];
		            c[j] = c[i];
		            c[i] = t;

		            String temp = w[j];
		            w[j] = w[i];
		            w[i] = temp;
		        }
		    }
		}

		// printing
		for(int i=0;i<k;i++)
		{
		    System.out.println(w[i] + " - " + c[i]);
		}
	}
}