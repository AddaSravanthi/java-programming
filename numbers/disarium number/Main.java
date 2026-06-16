//disarium Number
import java.util.Scanner;
class Main
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int t=n,c=0,sum=0;
		while(t!=0)
		{
			c++;
			t=t/10;
		}
		t=n;
		while(t!=0)
		{
			int r=t%10;
			sum=sum+(int)Math.pow(r,c--);
			t=t/10;
		}
		if(sum==n)
		{
			System.out.println(n+"is disarium");
		}
		else
		{
			System.out.println(n+"not a disarium");
		}
	}
}	