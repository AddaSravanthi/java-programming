/*Write a program to find out if there is any sequence of consecutive numbers 
in a given array, and print the sequence For example, if the input is
[7, 4, 6, 9, 1, 2, 3, 4, 30, 40, 32] Then the output should be [ 1, 2, 3, 4]*/
import java.util.Scanner;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        int max=0,d=0;
        for(int i=0;i<n;i++)
        {
            int num=a[i];
            int c=1;
            for(int j=0;j<n;j++)
            {
                if(a[j]==num+1)
               { 
                num++;
                c++;
                j=-1;
               }
            }
            if(c>max)
            {
                max=c;
                d=a[i];
            }
        }
        if(max>=2)
        {
        for(int i=0;i<max;i++)
        {
            System.out.print(d+++" ");
        }
        }
        else{
            System.out.print("not found");
        }
    }
}