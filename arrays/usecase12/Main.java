/*12.	Take the 4 array values form the user and print the values in a following order?
Input1: {3,4,2,5},	 Output1: {3,5,10,12}
Input2: {6,8,2,3},	 Output2: {6,8,11,13,16,18,21,23}
*/
import java.util.*;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        if(n==4)
        {
            int a[]=new int[n];
            for(int i=0;i<n;i++)
            {
                a[i]=s.nextInt();
            }
            int b[]=new int[a[1]];
            b[0] = a[0];
            int val = a[0];
            for(int i = 1; i <a[1]; i++)
            {
                if(i % 2 == 0)
                    val = val + a[3];
                else
                    val = val + a[2];

                b[i] = val;
            }

           /* for(int x:b)
            {
                System.out.print(x+" ");
            }*/
            System.out.print(Arrays.toString(b)+" ");
        }
    }
}