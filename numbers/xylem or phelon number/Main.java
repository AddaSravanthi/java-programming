/*xylennumber or phlenon number*/
import java.util.*;
public class Main
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n=sc.nextInt();
        int eSum=0,mSum=0;
        int temp=n;
        while(temp>0)
        {
            int r=temp%10;
            if(temp==n||temp<10)
            {
                eSum=eSum+r;
            }
            else
            {
                mSum=mSum+r;
            }
            temp=temp/10;
        }
        if(eSum==mSum)
        {
            System.out.println(n+" is a Xylem Number");
        }
        else
        {
            System.out.println(n+" is a Phloem Number");
        }
    }
}