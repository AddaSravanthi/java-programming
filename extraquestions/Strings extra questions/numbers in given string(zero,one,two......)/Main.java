/*Description:
Write a program to find how many times the numbers can be formed by using the characters of a given string.


Constraints:
Input             :  First line of input consists of one String with jumbled characters

Outut            :   print the output in following order 

Constraints  :  String will contain only alphabetical letters.

                         String will not containy any extra characters.


Example:
Input 1    :    "zerotwonine"

Output 1 :     zero - 1

                      two - 1

                      nine - 1

 

Input 2    :    "teihgeoneerthsixoenxsixis"

Output 2 :     one - 2

                      three - 1

                      six - 3

                      eight - 1

 

Input 3 :      "eonoezrvesenorezxisrhteegiehinentxisvenseixsinenvefiurofwot"

output 3 :    zero - 2
                    one - 1
                    two - 1
                    three - 1
                    four - 1
                    five - 1
                    six - 3
                    seven - 2
                    eight - 1
                    nine - 2


Explanation:
 NA*/
/*import java.util.*;
class Main
{
    public static void main(String args[])
    {
        //Write your code here.
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        String a[]={"zero","one","two","three","four","five","six","seven","eight","nine"};
        char b[]={'z','w','u','x','g','i','v','h','o','e'};
        int c[]={0,2,4,6,8,5,7,3,1,9};
        int count[]=new int[10];
        for(int i=0;i<b.length;i++){
           s=check(s,a[c[i]],b[i],count,c[i]);
        }
        for(int i=0;i<10;i++){
            if(count[i]!=0){
                System.out.println(a[i]+" - "+count[i]);
            }
        }
    }
    static String check(String s,String day,char ch,int[] count,int index){
        int ct=0;
        for(int i=0;i<s.length();i++){
             if(ch==s.charAt(i)){
                 ct++;
             }
        }
        if(ct>0){
            for(int i=0;i<day.length();i++){
                char k=day.charAt(i);
                for(int j=0;j<=ct;j++){
                    s=s.replaceFirst(k+"","");
                }
            }
            count[index]=ct;
        }
        return s;
    }
}*/
/*import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        String a[] = {"zero","one","two","three","four",
                      "five","six","seven","eight","nine"};

        char b[] = {'z','w','u','x','g','i','v','h','o','e'};

        int c[] = {0,2,4,6,8,5,7,3,1,9};

        int count[] = new int[10];

        for(int i=0;i<b.length;i++)
        {
            count[c[i]] = check(s,b[i]);

            if(count[c[i]] > 0)
            {
                for(int j=0;j<count[c[i]];j++)
                {
                    for(int k=0;k<a[c[i]].length();k++)
                    {
                        s = s.replaceFirst(a[c[i]].charAt(k)+"","");
                    }
                }
            }
        }

        for(int i=0;i<10;i++)
        {
            if(count[i] != 0)
            {
                System.out.println(a[i]+" - "+count[i]);
            }
        }
    }

    static int check(String s,char ch)
    {
        int ct = 0;

        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i) == ch)
            {
                ct++;
            }
        }

        return ct;
    }
}*/
import java.util.*;
class Main{
    static int check(String s,char ch)
    {
        int c=0;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)==ch)
            {
                c++;
            }
        }
        return c;
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        String a[]={"zero","one","two","three","four","five","six","seven","eight","nine"};
        char b[]={'z','w','u','x','g','o','h','f','v','i'};
        int c[]={0,2,4,6,8,1,3,5,7,9};
        int count[]=new int[10];
        for(int i=0;i<b.length;i++)
        {
            count[c[i]]=check(x,b[i]);
            if(count[c[i]]>0)
            {
                for(int j=0;j<count[c[i]];j++)
                {
                    for(int k=0;k<a[c[i]].length();k++)
                    {
                        //x=x.replaceFirst(a[c[i]].charAt(k)+"","");
                        x=x.replaceFirst(String.valueOf(a[c[i]].charAt(k)),"");
                    }
                }
            }
        }
        for(int i=0;i<10;i++)
        {
            if(count[i]!=0)
            {
            System.out.println(a[i]+"-"+count[i]);
            }
        }
    }
}