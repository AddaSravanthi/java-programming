/*10.	Print alternative even numbers from array.
Input:	6
		6 8 4 5 2 9
Output:6 4
*/
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int a[]=new int[n];
        int sum=0,c=0,d=0;
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            if(a[i]%2==0)
            {
                d++;
                if(d%2==1)
                {
                System.out.print(a[i]+" ");
                c++;
                sum=sum+a[i];
                }
            }
        }
        System.out.print("sum:"+sum+" count:"+c);
    }
}