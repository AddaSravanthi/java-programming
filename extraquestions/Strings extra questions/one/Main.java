//swap only letters
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        int n=x.length();
        char a[]=x.toCharArray();
        int l=0,r=n-1;
        while(l<r)
        {
            if(!Character.isLetter(a[l]))
            {
                l++;
            }
            else if(!Character.isLetter(a[r]))
            {
                r--;
            }
            else
            {
                char t=a[l];
                a[l]=a[r];
                a[r]=t;
                l++;
                r--;
            }
        }
        System.out.print(String.valueOf(a));
    }
}