/*13.	Write a Program to find out the MEAN value of a Given Array?
14.	Write a Program to find out the MEDIAN value of a Given Array?
15.	Write a Program to find out the MODE value of a Given Array?
*/
import java.util.*;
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
        int sum=0,c=0;
        for(int i=0;i<n;i++)
        {
            sum=sum+a[i];
            c++;
        }
        System.out.printf("%.2f",(float)sum/c);
        System.out.println();
        Arrays.sort(a);
        if(n%2==1)
        {
            System.out.println("median "+a[n/2]);
        }
        else{
            System.out.println("median "+(a[n/2]+a[n/2-1])/(2.0));
        }
        /*int mc=0,max=0;
        for(int i=0;i<n;i++)
        {
            int fc=0;
            for(int j=0;j<n;j++)
            {
                if(a[i]==a[j])
                {
                    fc++;
                }
            }
            if(fc>max && fc>1)
            {
                max=fc;
                mc=a[i];
            }
        }
        System.out.println(mc);*/
        int max = 0;

// find max frequency
for(int i = 0; i < n; i++)
{
    int fc = 0;
    for(int j = 0; j < n; j++)
    {
        if(a[i] == a[j])
        {
            fc++;
        }
    }
    if(fc > max)
    {
        max = fc;
    }
}

// print mode(s)
if(max == 1)
{
    System.out.println("No mode");
}
else
{
    System.out.print("Mode ");
    for(int i = 0; i < n; i++)
    {
        int fc = 0;
        boolean printed = false;

        for(int j = 0; j < i; j++)
        {
            if(a[i] == a[j])
            {
                printed = true;
                break;
            }
        }

        if(printed) continue;

        for(int j = 0; j < n; j++)
        {
            if(a[i] == a[j])
            {
                fc++;
            }
        }

        if(fc == max)
        {
            System.out.print(a[i] + " ");
        }
    }
}
        
    }
}