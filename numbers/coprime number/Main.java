//co prime numbers
import java.util.Scanner;
class Main
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		int a=s.nextInt();
		int b=s.nextInt();
		int c=0;
		if(a>b)
		{
			a=a+b-(b=a);
		}
		for(int i=a;i>=1;i--)
		{
			if(a%i==0 && b%i==0)
			{
				c=i;
				break;
			}
		}
		if(c==1)
		{
			System.out.print(a+" "+b+" are co-prime numbers");
		}
		else
		{
			System.out.print(a+" "+b+" are not co-prime numbers");
		}
	}
}
	