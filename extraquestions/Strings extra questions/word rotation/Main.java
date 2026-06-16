class Main
{
    public static void main(String args[])
    {
        //Write your code here.
        Scanner s=new Scanner(System.in);
        String x=s.next();
        int n=s.nextInt();
        char ch[]=x.toCharArray();
        int r=ch.length;
        int c=0;
       /* while(c<=n)
        {
            char t=ch[0];
            for(int i=0;i<ch.length-1;i++)
            {
                ch[i]=ch[i+1];
            }
            ch[ch.length-1]=t;
            c++;
            if(c==r+1)
            {
                System.out.print(String.valueOf(ch));
            }
        }*/
        //System.out.print(String.valueOf(ch));
        //System.out.print(new String(ch));
        while(c<n)
        {
            char t=ch[r-1];
            for(int i=r-1;i>=1;i--)
            {
                ch[i]=ch[i-1];
            }
            ch[0]=t;
            c++;
        }
        System.out.print(String.valueOf(ch));
        
    }
}