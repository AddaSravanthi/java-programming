//print prime numbers in a given string
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String a=s.nextLine();

        int x=a.indexOf('{');
        int y=a.indexOf('}');
        a=a.substring(x+1,y);

        String sa[]=a.split(",");

        for(int i=0;i<sa.length;i++)
        {
            int n=Integer.parseInt(sa[i]);
            int f=0;

            for(int j=1;j<=n;j++)   
            {
                if(n%j==0)
                {
                    f++;
                }
            }

            if(f==2)
            {
                System.out.println(n);
            }
        }
    }
}