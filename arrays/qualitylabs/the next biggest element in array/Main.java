/*. print the next biggest element in array (select the element from array randomly and find next bigger number after that number).
	Ex: [3 6 8 23 54 7 12 33]
	if i select 23 then out put is :33
	if i select 8 then out put is : 12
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
        int k=s.nextInt();
        int next=Integer.MAX_VALUE;
        boolean b=false;
        for(int i=0;i<n;i++)
        {
            if(a[i]>k && a[i]<next)
            {
                next=a[i];
                b=true;
            }
        }
        if(b)
        {
            System.out.print("next biggest element is "+next);
        }
        else{
            System.out.print("no bigger element found");
        }
    }
}
