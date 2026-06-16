import java.util.Scanner;
class Main
{
	static boolean isprime(int n)
	{
		if(n==1)
			return false;
		int c=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				c++;
			}
		}
		if(c==2)
			return true;
		else
			return false;
	}		
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		int n=Math.abs(s.nextInt());
		int t=n,dc=0;
		while(t!=0)
		{
			t=t/10;
			dc++;
		}
		boolean circular=true;
		for(int i=1;i<=dc;i++)
		{
			if(!isprime(n))
			{
				circular=false;
			}
			n=n%10*(int)Math.pow(10,dc-1)+n/10;
			
		}
		if(circular)
		{
			System.out.println("circular prime");

		}
		else
		{
			System.out.println("not a circular prime");
		}
	}
}