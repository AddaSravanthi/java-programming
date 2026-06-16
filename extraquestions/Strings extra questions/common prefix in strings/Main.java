/*Write a program to print the The longest common prefix for an array of strings.


Constraints:
Input :               First line of input consists of one integer value represents array size.

                          Second line of input consists of few string values.

Output :            Print the longest common prefix of array of strings.

constraints :     If there is no common prefix then print null;


Example:
Input1 :        3

                      flower   flow   float

Output1 :      flo

 

Input 2 :        3

                      flow  flow  flow 

Output 2 :    flow

 

Input 3 :      3

                     rahul   rani   anil

Output 3 :   null

 


Explanation:
NA*/
import java.util.*;
class Main
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		String a[] = new String[n];
		for(int i = 0;i<n;i++)
			a[i] = sc.next();
		String k = "";
		for(int i =0;i<a[0].length();i++)
		{	
			k = k+a[0].charAt(i);
			for(int j  = 1;j<n;j++)
			{
				if(!a[j].startsWith(k))
				{
					k = k.substring(0,k.length()-1);
					break;
				}
			}	
		}	
		if(k.isEmpty())
			System.out.print("null");
		else
			System.out.print(k);		
	}
}