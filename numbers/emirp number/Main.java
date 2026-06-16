//Emirp Number
import java.util.Scanner;
class Main
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int fc=0,f=0,c=0;
		int t=n;
		int rev=0;
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				fc++;
			}
		}
		if(fc==2)
		{
			c++;
		}
		while(t!=0)
		{
			int r=t%10;
			rev=rev*10+r;
			t=t/10;
		}
		for(int i=1;i<=rev;i++)
		{
			if(rev%i==0)
			{
				f++;
			}
		}
		if(f==2)
		{
			c++;
		}
		if(c==2)
		{
			System.out.print(n+" is a emirp number");
		}
		else
		{
			System.out.print(n+" not a emirp number");	
		}
	}
}