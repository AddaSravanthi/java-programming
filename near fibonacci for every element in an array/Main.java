/*import java.util.Scanner;
class Main
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);

		int n=s.nextInt();        
		int arr[]=new int[n];

		for(int i=0;i<n;i++)
		{
			arr[i]=s.nextInt();   
		}

		for(int i=0;i<n;i++)
		{
			int num=arr[i];

			int x=0,y=0;
			int a=0,b=1;

			if(num<=0)
			{
				System.out.print(0+" ");
			}
			else
			{
				while(b<num)
				{
					int c=a+b;
					a=b;
					b=c;
				}

				x=a;
				y=b;

				if(num-x > y-num)
				{
					System.out.print(y+" ");
				}
				else if(num-x < y-num)
				{
					System.out.print(x+" ");
				}
				else
				{
					// ✅ FIX: avoid duplicate when x == y
					if(x == y)
						System.out.print(x+" ");
					else
						System.out.print(x+" "+y+" ");
				}
			}
		}
	}
}*/
import java.util.Scanner;
class Main
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);

		int n=s.nextInt();        
		int arr[]=new int[n];

		for(int i=0;i<n;i++)
		{
			arr[i]=s.nextInt();   
		}

		for(int i=0;i<n;i++)
		{
			int num=arr[i];

			int x=0,y=0;
			int a=0,b=1;

			if(num<=0)
			{
				System.out.print(0+" ");
			}
			else
			{
				while(b<num)
				{
					int c=a+b;
					a=b;
					b=c;
				}

				x=a;
				y=b;

				// ✅ NEW: if number itself is fibonacci, skip it
				if(num == x || num == y)
				{
					// move to next fibonacci
					int c = x + y;
					x = a - (b - a); // previous of x
					y = c;           // next of y
				}

				if(num-x > y-num)
				{
					System.out.println(y+" ");
				}
				else if(num-x < y-num)
				{
					System.out.println(x+" ");
				}
				else
				{
					System.out.println(x+" "+y+" ");
				}
			}
		}
	}
}