//5.	Input: Character array {‘c’,’v’,’c’,’o’,’r’,’p’}, output:1 (Number of vowels)
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        char a[]=new char[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.next().charAt(0);
        }
        int v=0;
        for(int i=0;i<n;i++)
        {
            char ch=a[i];
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' ||
             ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')

            {
                v++;
            }
        }
        System.out.print(v);
    }
}