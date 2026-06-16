import java.util.Scanner;
class Main
{
    /*static int isnonfib(int n)
    {
        int a=0,b=1,c=0,d=0;
        for(int i=1;;i++)
        {
            while(c<i)
            {
            c=a+b;
            a=b;
            b=c;
            }
            if(c!=i)
            {
                d++;
            }
            if(d==n)
            {
               return i; 
            }
        }
        
    }*/
    static int isnonfib(int n)
    {
        int a=0,b=1,c=0,d=0;
        for(int i=1; ;i++)
        {
            while(c<i)
            {
                c=a+b;
                a=b;
                b=c;
            }
            if(c!=i)
            {
                d++;
            }
            if(d==n)
            {
                return i;
            }
        }
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=isnonfib(i+1);
        }
        for(int i:a)
        {
            System.out.print(i+" ");
        }
    }
}