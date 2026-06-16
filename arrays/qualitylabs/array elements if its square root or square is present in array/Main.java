/*print the array elements if its square root or square is present in array.
	Ex:[6 5 9 25 4 81 7 3]
	Answer is : [ 5 9 25 81 3]
*/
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
        for(int i=0;i<n;i++)
        {
            int num=a[i];
            boolean b=false;
            for(int j=0;j<n;j++)
            {
                if(i!=j)
                {
                    if(a[j]==num*num || a[j]*a[j]==num)
                    {
                        b=true;
                        break;
                    }
                }
            }
            boolean e=false;
            for(int k=0;k<i;k++)
            {
                if(a[k]==num)
                {
                    e=true;
                    break;
                }
            }
            
            if(b && !e)
            {
                System.out.print(num+" ");
            }
        }
    }
}