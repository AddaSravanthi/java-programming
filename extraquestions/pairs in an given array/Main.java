import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            int c=0;
            for(int j=i;j>=0;j--)
            {
                if(a[i]==a[j])
                {
                    c++;
                }
            }
            if(c%2==0)
            {
                System.out.print(a[i]+" "+a[i]);
                System.out.println();
            }
            
        }
    }
}