/*9.	Write a program to check given matrix is identity matrix or not.

Input : 3
             1 0 0
             0 1 0
             0 0 1

Output : Identity Matrix
*/
import java.util.*;

class Main {
    public static void main(String args[]) {
        
        Scanner s = new Scanner(System.in);

        int r = s.nextInt();
        int c = s.nextInt();

        int a[][] = new int[r][c];

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                a[i][j] = s.nextInt();
            }
        }

        boolean b = true;
        if(r != c) {
            b = false;
        }
        else {
            for(int i = 0; i < r; i++) {
                for(int j = 0; j < c; j++) {

                    if(i == j) {
                        if(a[i][j] != 1) {
                            b = false;
                        }
                    }
                    else {
                        if(a[i][j] != 0) {
                            b = false;
                        }
                    }
                }
            }
        }

        if(b == true) {
            System.out.print("Identity Matrix");
        }
        else {
            System.out.print("Not Identity Matrix");
        }
    }
}/*import java.util.*;
class A{
    public static void main(String []asdf)
    {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        if(r!=c)
        {
            System.out.print("InvaliD InPuts");
        }
        else
        {
            int a[][]=new int[r][c];
            for(int i=0;i<r;i++)
            {
                for(int j=0;j<c;j++)
                {
                    a[i][j]=sc.nextInt();
                }
            }
            int d=0,e=0;
            for(int i=0;i<r;i++)
            {
                for(int j=0;j<c;j++)
                {
                    if(a[i][j]==1 &&i==j)
                    { 
                        d++;
                    }
                    else if(a[i][j]!=0)
                    {
                        e++;
                    }
                }
            }
            if(d==r && e==0)
            {
               System.out.println("Identity Matrix"); 
            }
            else
            {
                System.out.println("Non Identity Matrix");
            }
        }
        
    }
}*/