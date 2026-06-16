import java.util.Scanner;
class Main
{
	static int p=2;
	static int a=0,b=1;
	static void isPrime()
	{
		while(p>0)
		{
			int fc=0;
			for(int i=1;i<=p;i++)
			{
				if(p%i==0)
				{
					fc++;
				}
			}
			if(fc==2)
			{
				System.out.print(p+" ");
				p++;
				break;
			}
			p++;
		}
	}
	static void isFib()
	{
		System.out.print(a+" ");
		int c=a+b;
		a=b;
		b=c;
	}
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int c=1;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=i;j++)
			{
				
				if(c%2==1)
				{
					isPrime();
				}
				else
				{
					isFib();
				}
				c++;
			}
			System.out.println();
		}
	}
}
	