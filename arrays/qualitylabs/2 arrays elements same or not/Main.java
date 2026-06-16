/*two arrays consits same elements or not*/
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
        int m=s.nextInt();
        int b[]=new int[m];
        for(int i=0;i<m;i++)
        {
            b[i]=s.nextInt();
        }
        if(n!=m)
        {
            System.out.print("not contain same elements");
            return;
        }
        int v[]=new int[m];
        boolean d=true;
        for(int i=0;i<n;i++)
        {
            boolean c=false;
            for(int j=0;j<m;j++)
            {
                if(v[j]!=-1 && a[i]==b[j])
                {
                    v[j]=-1;
                    c=true;
                    break;
                    
                }
            }
            if(!c)
            {
                d=false;
                break;
            }
        }
        if(d)
        {
            System.out.println("have same elments");
        }
        else{
            System.out.print("not consists same elements");
        }
    }
}