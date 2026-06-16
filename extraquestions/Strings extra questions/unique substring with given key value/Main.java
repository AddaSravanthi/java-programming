/*Write a program to print unique sub strings with given key value


Constraints:
Input :                     First line of input consists of one String value

                                Second line of input consists of one integer value  which represents key value          

Output :                  Print the unique substrings            

Constraints :           NA


Example:
Input 1 :               AAABCADDE

                             3               

Output 1 :           A

                             BCA

                             DE

 

Input 2 :         CADAAABDEFHGCKC

                        4        

Output 2:       CAD

                       ABD

                       EFHG

                       CK

 


Explanation:
   

Input 1 :               AAABCADDE

                             3               

Output 1 :           A

                             BCA

                             DE

Explanation :      There are three substrings of length 3  to consider: 'AAA', 'BCA' and 'DDE'. The first substring is all 'A' characters, so  A . The second substring has all distinct characters, so BCA. The third substring has 2 different characters, so DE. Note that a subsequence maintains the original order of characters encountered. The order of characters in each subsequence shown is important.

 

Input 2 :         CADAAABDEFHGCKC

                        4        

Output 2:       CAD

                       ABD

                       EFHG

                       CK

Explanation :      There are four substrings of length 4  to consider: 'CADA', 'AABD', 'EFHG' and 'CKC'. The first substring has 3 different characters, so CAD . The second substring has 3 different characters, so ABD. The third substring has all distinct characters, so EFHG, The Fourth substring has 2 different characters, so CK . Note that a subsequence maintains the original order of characters encountered. The order of characters in each subsequence shown is important.*/
import java.util.*;
class Main
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		int k = sc.nextInt();
		for(int i = 0;i<s.length();i=i+k)
		{	
			String t ="";
			if((i+k)<=s.length())
				 t = s.substring(i,i+k);
			else
				t = s.substring(i);
			LinkedHashSet<Character> lh = new LinkedHashSet<>();
			for(int j = 0;j<t.length();j++)
			{	
				lh.add(t.charAt(j));
			}
			for(Character d : lh)
				System.out.print(d);
			System.out.println();
		}
	}
}