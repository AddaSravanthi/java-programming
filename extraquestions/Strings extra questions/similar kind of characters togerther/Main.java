/*Write a program to print the similar characters in a given string togetherly.


Constraints:
Input :                First line input consists of one String

Output :             Print the output after grouping the similar characters togetherly 

Constraints :      NA


Example:
Input 1 :           karnataka

Output 1 :        kkaaaarnt

Input 2 :           career

Output 2 :        carree

Input 3 :           kakinada

Output 3 :        kkaaaind


Explanation:
NA


*/
import java.util.*;
class Main
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        char[] arr=s.toCharArray();
        String str="";
        boolean[] b=new boolean[arr.length];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr.length;j++)
            {
                if(arr[i]==arr[j] && !b[j])
                {
                    b[j]=true;
                    str+=arr[j];
                }
            }
        }
        System.out.println(str);
    }
}
