import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String m=s.nextLine().toLowerCase();
        char c[]=m.toCharArray();
        char ch[]=new char[c.length];
        int k=0;
        for(int i=0;i<c.length;i++)
        {
            char t=c[i];
            if(t=='a' || t=='e'||t=='o'||t=='i'||t=='u')
            {
                ch[k++]=c[i];
            }
        }
        for(int i=0;i<k;i++)
        {
            for(int j=i+1;j<k;j++)
            {
                if(ch[i]>ch[j])
                {
                    char n=ch[i];
                    ch[i]=ch[j];
                    ch[j]=n;
                }
            }
        }
        //Arrays.sort(ch,0,k);
        int z=0;
        for(int i=0;i<c.length;i++)
        {
            char t=c[i];
            if(t=='a' || t=='e'||t=='o'||t=='i'||t=='u')
            {
                c[i] = ch[z++];
            }
        }
        for(int i=0;i<c.length;i++)
        {
            System.out.print(c[i]);
        }
        System.out.println();
        System.out.print(String.valueOf(c));
        
    }
}