/*Write a program to find the index values of a given word in a given String? */
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        String t=s.nextLine();
        int k=x.indexOf(t);
        while(k!=-1)
        {
            int i;
            for(i=k;i<t.length()+k;i++)
            {
                System.out.print(i+" ");
            }
            System.out.println();
            k=x.indexOf(t,i);
        }
        
    }
}