// print all the subsquence which are in the ascending order 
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
        int k=(int)Math.pow(2,n);
        for(int i=1;i<k;i++)
        {
            int t=i,c=0,prev=0,d=0;
            String m="";
            boolean flag=true;
            while(t!=0)
            {
                int r=t%2;
                if(r==1)
                {
                    if(a[c]>prev)
                    {
                    prev=a[c];
                    m=m+prev+" ";
                    d++;
                    }
                    else{
                        flag=false;
                        break;
                    }
                }
                t=t/2;
                c++;
            }
            if(flag && d>1)
            {               
            System.out.print(m+" ");
            System.out.println();
                
            }
            
            
        }
    }
}
