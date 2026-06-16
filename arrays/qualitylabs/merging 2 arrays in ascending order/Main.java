/*. Merging the 2 arrays in ascending order */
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
        int m=s.nextInt();
        int b[]=new int[m];
        for(int i=0;i<m;i++)
        {
            b[i]=s.nextInt();
        }
        int res[]=new int[n+m];
       /* for(int i=0;i<n;i++)
        {
            res[i]=a[i];
        }
        for(int i=0;i<m;i++)
        {
            res[n+i]=b[i];
        }
        for(int i=0;i<res.length-1;i++)
        {
            for(int j=0;j<res.length-1;j++)
            {
                if(res[j]>res[j+1])
                {
                    int t=res[j];
                    res[j]=res[j+1];
                    res[j+1]=t;
                }
            }
        }*/
        int i=0,j=0,c=0;
        while(i<n && j<m)
        {
            if(a[i]<b[j])
            {
                res[c++]=a[i++];
            }
            else{
                res[c++]=b[j++];
            }
        }
        while(i<n)
        {
            res[c++]=a[i++];
        }
        while(j<m)
        {
            res[c++]=b[j++];
        }
        for(int k=0;k<res.length;k++)
        {
            System.out.print(res[k]+" ");
        }
    }
}
