/*1. Write a Program to print the alternative characters in a given String input? 
2. Write a Program to print the alternative vowels in a given string? 
3. Write a program to print the biggest / longest word in a given String? 
4. Write a Program to print the ASCII key values of a given String characters? 
5. Write a Program to print the index of a given character in a given string? 
6. Write a Program to print the last index of a given character in a given string? 
7. Write a Program to print the all the index’s of a  given character in a given string? 
8. Write a Program to print the given input in lowercase and  uppercase? 
9. Write a Program to print the string value from certain index to the end of the given String? 
10. Write a Program to print the String value from certain index to certain index of  a given 
string? 
11. Write a Program to store the given String in character array and then print that character 
array? 
12. Write a Program to check the given character/String in a another given String? 
13. Write a Program to replace the all comma’s by space in a given string? 
14. Write a Program to replace the one  word by another word in a given string? 
15. Write a Program to split the given String into individual words? 
16. Write a Program to understand the use of the trim method in strings? 
17. Write a Program to understand that where we have to use == and equals Method  in strings? 
18. Write a Program to understand equalsIgnoreCase method in strings? 
19. Write a Program to check which is first word in dictionary order of given two words? 
20. Write a Program to check which is first word in dictionary order of given two words by 
ignoring Case? 
*/
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.next();
        String y=s.next();
        //char ch=s.next().charAt(0);
        /*int c=0;
       for(int i=0;i<x.length();i++)
       {
          c++;
          if(c%2==1)
          {
              System.out.print(x.charAt(i)+" ");
          }
       }*/ //1
       /*int c=0;
       for(int i=0;i<x.length();i++)
       {
           int ch=x.charAt(i);
           if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
           {
               c++;
               if(c%2==1)
               {
                   System.out.print(x.charAt(i)+" ");
               }
           }
       }*///2
       /*String x=s.nextLine();
       String a[]=x.split(" ");
       //System.out.print(Arrays.toString(a));
       int max=Integer.MIN_VALUE;
       String k="";
       for(int i=0;i<a.length;i++)
       {
           int n=a[i].length();
           if(n>=max)
           {
               max=n;
               k=a[i];
           }
       }
       System.out.println(k+" "+max);*/ //3
       /*for(int i=0;i<x.length();i++)
       {
           System.out.print(x.codePointAt(i)+" ");
       }*/ //4
       //char ch=s.next().charAt(0);
      // System.out.print(x.indexOf(ch)+" "); //5
       //System.out.print(x.lastIndexOf(ch)+" ");//6
       /*for(int i=0;i<x.length();i++)
       {
           if(ch==x.charAt(i))
           {
               System.out.print(i+" ");
           }
       }*/ // 7
       /*System.out.println(x.toUpperCase());
       System.out.println(x.toLowerCase());*/ //8
       //System.out.println(x.substring(2)); //9
       //System.out.println(x.substring(2,6)); //10
       /*char m[]=x.toCharArray();
       System.out.println(Arrays.toString(m));*/ //11
      /* System.out.println(x.contains(y));
       System.out.println(x.contains(String.valueOf(ch)));*/ //12
       String b=s.nextLine();
       //System.out.println(b.replace(',',' '));*/ //13
       //System.out.println(b.replace("no","know")); //14
       /*String v[]=b.split(" ");
       System.out.println(Arrays.toString(v));*///15
       //System.out.print(b.trim()); //16
       /*System.out.println(x==y);
       System.out.println(x.equals(y));*/ //17
      // System.out.println(x.equalsIgnoreCase(y)); 18
      /*if(x.compareTo(y) < 0)
      {
          System.out.print(x+" "+y+" are in dictionary order ");
      }
      else if(x.compareTo(y) > 0)
      {
          System.out.print(x+" "+y+" are not dictionary order ");
      }
      else
      {
          System.out.println("both are equal");
      }*/ //19
      /*if(x.compareToIgnoreCase(y) < 0)
      {
          System.out.print(x+" "+y+" are in dictionary order ");
      }
      else if(x.compareToIgnoreCase(y) > 0)
      {
          System.out.print(x+" "+y+" are not dictionary order ");
      }
      else
      {
          System.out.println("both are equal");
      }*/ //20
       
       
       
    }
}