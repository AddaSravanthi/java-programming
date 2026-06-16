import java.util.Scanner;
class Main
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int x=0,y=0;
		int a=0,b=1;
		if(n<=0)
		{
			System.out.print(0);
		}
		else
		{
			while(b<=n)
			{
				if(b==n)
				{
					x=a;
					y=a+b;
					break;
				}
				int c=a+b;
				a=b;
				b=c;
			}
			if(b>n)
			{
				x=a;
				y=b;
			}
			if(n-x > y-n)
			{
				System.out.print(y);
			}
			else if(n-x<y-n)
			{
				System.out.print(x);
			}
			else
			{
				System.out.print(x+" "+y);
			}
		}
	}
}
