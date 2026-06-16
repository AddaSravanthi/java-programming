/*import java.util.*;

class Main{

    static boolean keyboard(String z)
    {
        z = z.toLowerCase();

        String kb[] = {
            "qwertyuiop",
            "asdfghjkl",
            "zxcvbnm"
        };

        int k = -1;

        char ch = z.charAt(0);

        // find row
        for(int i=0;i<kb.length;i++)
        {
            if(kb[i].contains(ch + ""))
            {
                k = i;
                break;
            }
        }

        // check all chars in same row
        for(int i=0;i<z.length();i++)
        {
            char zch = z.charAt(i);

            if(!kb[k].contains(zch + ""))
            {
                return false;
            }
        }

        return true;
    }

    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);

        String m=s.nextLine();
        String sa[]=m.split(" ");
        int n=sa.length;
        int c = 0;

        for(int i=0;i<n;i++)
        {
            if(keyboard(sa[i]))
            {
                System.out.print(sa[i] + " ");
                c++;
            }
        }

        if(c == 0)
        {
            System.out.print("[ ]");
        }
    }
}*/
/*import java.util.*;
public class Main
{
    public static boolean check(String s)
    {
        String key[]={"qwertyuiopQWERTYUIOP","asdfghjklASDFGHJKL","zxcvbnmZXCVBNM"};
        int index=-1;
        char ch=s.charAt(0);
        String o=""+ch;
        for(int i=0;i<3;i++)
        {
            if(key[i].contains(o))
            {
                index=i;
                break;
            }
        }
        //System.out.println(index);
        int c=0;
        for(int i=0;i<s.length();i++)
        {
            String x=""+s.charAt(i);
            if(key[index].contains(x))
                c++;
        }
        //System.out.println(c);
        if(c==s.length())
            return true;
        else
            return false;
    }
    public static void main(String[] args)
    {
        //write your code here
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n>=1 && n<=20)
        {
            String s[]=new String[n];
            for(int i=0;i<n;i++)
                s[i]=sc.next();
            int f=0;
            for(int i=0;i<n;i++)
            {
                if(check(s[i].toLowerCase()))
                {
                    System.out.print(s[i]+" ");
                    f=1;
                }
            }
            if(f==0)
                System.out.print("[]");
        }
    }
    
}*/

/*Given an array of strings words, return the words that can be typed using letters of the alphabet on only one row of American keyboard like the image below.

In the American keyboard:

the first row consists of the characters "qwertyuiop",
the second row consists of the characters "asdfghjkl", and
the third row consists of the characters "zxcvbnm".
If no words found then print []

 



Constraints:
1 <= words.length <= 20
1 <= words[i].length <= 100
words[i] consists of English letters (both lowercase and uppercase). 

Example:
Input:   4

            Hello  Alaska  Dad  Peace

Output: Alaska  Dad

 

 

Input:  1

             omk

Output: [ ]

 

 

Input: 2

            adsdf  sfd

Output: adsdf  sfd


Explanation:
Input:   4

            Hello  Alaska  Dad  Peace

Output: Alaska  Dad

Explanation : Alaska and Dad are in the same row


*/
import java.util.*;
public class Main
{
    public static void main(String[] args)
    {
        //write your code here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s[] = new String[n];
        int k = 0;
          for(int i=0;i<n;i++)
                s[i] = sc.next();
                
            String one="qwertyuiopQWERTYUIOP";
            String two = "asdfghjklASDFGHJKL";
            String thre = "zxcvbnmZXCVBNM";
            String r="";
            for(int i=0;i<n;i++)
            {
                int z = 0;
                String x = s[i];
                char ch = x.charAt(0);
                if(one.indexOf(ch)!=-1)
                    r = one;
                else if(two.indexOf(ch)!=-1) r = two;
                else if(thre.indexOf(ch)!=-1) r = thre;
                 for(int j=0;j<x.length();j++)
                 {
                     char c1 = x.charAt(j);
                     if(r.indexOf(c1)==-1)
                     {
                         z=1;
                         break;
                     }
                         
                        
                        
                 }
                 if(z==0){
                     k=1;
                     System.out.print(s[i]+" ");
                 }
                    
                
            
            }
            if(k==0)
                System.out.println("[]");
        
        
    }
    
}