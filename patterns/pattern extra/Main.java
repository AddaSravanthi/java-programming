/*import java.util.*;
class Main{
    public static void main(String []asfd)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        n=(int)Math.abs(n);
        if(n<=0)
        {
            System.out.print("Invalid Input");
        }
        else
        {
            int k=n,z=1; 
            for(int i=1; i<=n; i++)
            {
                   int s=z,t=n-i+1;
                for(int j=1; j<=i; j++)
                {
                    System.out.print(s+" ");
                    s=s-t;
                    t++;
                
                }
                z=z+k--;
                System.out.println();
            }
        }
    }
}*/
import java.util.*;
class Main{
    public static void main(String []asfd)
    {
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       if(n==0)
       {
          System.out.println("Invalid Input"); 
       }
       else
       {
           if(n<0)
           {
               n=-(n);
           }
           int k=1;
           for(int i=n;i>0;i--)
           {
               int c=k;
               for(int j=i;j<=n;j++)
               {
                   System.out.print(k+" ");
                   k=k-j;
               }
               k=c+i;
               System.out.println();
           }
       }
    }
}
