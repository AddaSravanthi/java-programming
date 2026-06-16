/*Write a program to print the maximum length of a substring that contains only vowels.


Constraints:
Input:         

First line of the input consists of one String value s.

Output:

Print a single integer representing the maximum length of a substring that contains only vowels.

A substring is a continuous sequence of characters within a string.

Constraints:

The vowels can be either lowercase or uppercase (i.e., 'a', 'e', 'i', 'o', 'u' and 'A', 'E', 'I', 'O', 'U').


Example:
Input1:             HellooAappleE

Output1:          4

 

Input2:             ge tO utQUe1U@ee

Output2:          2

 

Input3:             rhythm2@

Output3:          0


Explanation:
Input1:             HellooAappleE

Output1:          4

Explanation:

Vowel-only substrings are:

-> e, o, oo, ooA, ooAa, o, oA, oAa, A, Aa, a, e, E, eE

Longest Substring is

-> ooAa (Length = 4)

 

Input2:             ge tO utQUe1U@ee

Output2:          2

Explanation:

Vowel-only substrings are:

-> e, O, u, U, e, Ue, U, e, e, ee

Longest Substring is

-> Ue (or) ee (Length = 2)

 */import java.util.*;
import java.util.regex.*;
class Main{
     public static void main(String[] args){
     Scanner sc=new Scanner(System.in);
     String s=sc.nextLine();
     String res="";
     int c=0;
     int n=s.length();
     for(int i=0;i<n;i++){
         for(int j=i;j<n;j++){
            String k1=s.substring(i,j+1);
             if(isMatch(k1)){
                 if(k1.length()>res.length()){
                     res=k1;
                     c=res.length();
                 }
             }
             
         }
     }
    System.out.print(c);
     }
     static boolean isMatch(String s){
        
         int c=0;
         for(int i=0;i<s.length();i++)
         {
             char ch=s.charAt(i);
             if(ch=='A'|| ch=='E'|| ch=='I'|| ch=='O'|| ch=='U'||
                 ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                 {
                     c=0;
             }
             else
             {
                     c++;
                     break;
            }
         }
         if(c==0){
             return true;
         }
         return false;
     }
}