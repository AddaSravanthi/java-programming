/*Write a program to find the given word or a character is present or not in a given String?*/
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        //String word=s.nextLine();
        char ch=s.next().charAt(0);
        /*if(x.contains(word))
        {
            System.out.print("present");
        }
        else{
            System.out.print("not present");
        }*/
        if(x.contains(String.valueOf(ch)))
        {
            System.out.print("present");
        }
        else{
            System.out.print("not present");
        }
    }
}