/*11.	Find the Given 2D array is  Equal Row Matrix or Equal Column Matrix?
Ex1: Input: {{2,2,2},{5,5,5},{6,6,6}} Output: Equal Row Matrix     
 Ex2: input: {{1,2,3},{1,2,3},{1,2,3}} output: Equal Column Matrix*/
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int r=s.nextInt();
        int c=s.nextInt();
        int a[][]=new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                a[i][j]=s.nextInt();
            }
        }
        if(r==c)
        {
        int rc=0,cc=0;
        for(int i=0;i<r;i++)
        {
            int re=a[i][0];
            int ce=a[0][i];
            for(int j=0;j<c;j++)
            {
                if(a[i][j]==re)
                {
                    rc++;
                }
                if(a[j][i]==ce)
                {
                    cc++;
                }
            }
        }
        if(rc == r*c && cc == r*c)
    		    System.out.println("Both row and column matrix");
    		else if(rc == r*c)
    		    System.out.println("Equal Row Matrix");
    		else if(cc == r*c)
    		    System.out.println("Equal Column Matrix");
    		else
    		    System.out.println("invalid matrix");

        }
        else{
            int rc = 0, cc = 0;
		    for(int i=0;i<r;i++){
		        int re = a[i][0];
		        for(int j=0;j<c;j++){
		            if(a[i][j]==re)
		                rc++;
		        }
		    }
		    for(int i=0;i<c;i++){
		        int ce = a[0][i];
		        for(int j=0;j<r;j++){
		            if(a[j][i]==ce)
		                cc++;
		        }
		    }
		    if(rc == r*c && cc == r*c)
    		    System.out.println("Both row and column matrix");
    		else if(rc == r*c)
    		    System.out.println("Equal Row Matrix");
    		else if(cc == r*c)
    		    System.out.println("Equal Column Matrix");
    		else
    		    System.out.println("invalid matrix");
		}

        }
    
}