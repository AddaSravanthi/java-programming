/*Write a program to convert the given array into two sub arrays array 1 should have
all the perfect square numbers and array 2 should have all the remaining element. 
input : [12, 20, 4, 100, 9, 25]
output: [4, 100, 9, 25]  [12, 20]
*/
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
        int sq[]=new int[n];
        int ot[]=new int[n];
        int c=0,d=0;
        for(int i=0;i<n;i++)
        {
            int num=a[i];
            int r=(int)Math.sqrt(num);
            if(r*r==num)
            {
                sq[c++]=a[i];
            }
            else{
                ot[d++]=a[i];
            }
        }
        if(c>0)
        {
            for(int i=0;i<c;i++)
            {
                System.out.print(sq[i]+" ");
            }
        }
        else
        {
            System.out.print("no square elemnets found");
        }
        System.out.println();
        
        for(int i=0;i<d;i++)
        {
            System.out.print(ot[i]+" ");
        }
    }
}