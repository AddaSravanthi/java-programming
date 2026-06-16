import java.util.Scanner;
class Main
{
    static int isFib(int n)
    {
    int a = 0, b = 1;

    for(int i = 1; i < n; i++)
    {
        int c = a + b;
        a = b;
        b = c;
    }

    return a;
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int e=n*(n+1)/2;
        int a[]=new int[e];
        for(int i=0;i<e;i++)
        {
            a[i]=isFib(i+1);
        }
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}