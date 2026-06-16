import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.next();
        char ch[]=x.toCharArray();
        int n=ch.length;
        int c=0;
        while(c<n)
        {
            c++;
            char t=ch[n-1];
            for(int i=n-1;i>=1;i--)
            {
                ch[i]=ch[i-1];
            }
            ch[0]=t;
    
        
        System.out.println(String.valueOf(ch));
        
        //System.out.println();
        }
    }
}