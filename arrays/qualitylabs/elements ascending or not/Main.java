/*Write a program to check if the elements of an array are in ascending order For example
if the input array [ 1, 2, 50, 55, 90,100] then the output should be “Elements in the array 
are in ascending order” if the input array [ 1, 2, 90, 55, 60, 100] then the output should be 
“Elements in the array are NOT in ascending order”*/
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
        boolean b=true;
        boolean c=true;
        for(int i=0;i<n-1;i++)
        {
            if(a[i]>a[i+1])
            {
                b=false;
                break;
            }
            
        }
        if(b)
        {
            System.out.println("Ascending order");
        }
        else{
            System.out.print("not in ascending order");
        }
    }
}