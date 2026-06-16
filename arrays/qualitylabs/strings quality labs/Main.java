//last Character in each word
/*import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        String a[]=x.split(" ");
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i].charAt(a[i].length()-1));
        }
    }
}*/
//2 strings same or not
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        String a[]=new String[n];
        String b[]=new String[n];
        for(int i=0;i<n;i++)
        {
            a[i]=s.next();
            
        }
        for(int j=0;j<n;j++)
        {
            b[j]=s.next();
        }
        int c=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(a[i].equals(b[j]))
                {
                    c++;
                }
            }
        }
        if(c==n)
        {
            System.out.print("same");
        }
        else
        {
            System.out.print("not same");
        }
    }
}
