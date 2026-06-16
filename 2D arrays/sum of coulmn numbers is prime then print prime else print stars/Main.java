import java.util.*;
class Main
{
    static boolean prime(int n)
    {
        for(int i=2;i*i<=n;i++)
        {
            if(n%i==0)
            return false;
        }
        return true;
    }
    public static void main(String args[])
    {
        //Write your code here.    
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        if(r<=0||c<=0)
        {
            System.out.println("Invalid Input");
            return;
        }
        int a[][]=new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        String b[][]=new String[r][c];
        for(int i=0;i<c;i++)
        {
            
            int sum=0;
            for(int j=0;j<r;j++)
            {
                sum+=a[j][i];
                
            }
            boolean t=prime(sum);
            for(int j=0;j<r;j++)
            {
                if(t)
                b[j][i]=""+a[j][i];
                else
                b[j][i]="*";
               // System.out.println(b[j][i]);
                
            }
            
        }
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }
    }
}