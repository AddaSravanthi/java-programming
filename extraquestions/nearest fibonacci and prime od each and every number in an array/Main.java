/*print near fibonacci of each number in a given array*/
/*nearestprime number of an array*/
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
					System.out.print(x+" "+y+" ");
				}
			}
		}
	}
}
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
			int num = arr[i];

			if(num==1)
			{
				System.out.println(2);
			}
			else
			{
				int fp=0,bp=0;

			
				for(int k=num+1;;k++)
				{
					int fc=0;
					for(int j=2;j<=k;j++)
					{
						if(k%j==0)
						{
							fc++;
						}
					}
					if(fc==1)
					{
						fp=k;
						break;
					}
				}

				// backward prime
				for(int k=num-1;k>=2;k--)
				{
					int fc=0;
					for(int j=2;j<=k;j++)
					{
						if(k%j==0)
						{
							fc++;
				
						}
					}
					if(fc==1)
					{
						bp=k;
						break;
					}
				}

				if(fp-num > num-bp)
				{
					System.out.println(bp);
				}
				else if(fp-num < num-bp)
				{
					System.out.println(fp);
				}
				else
				{
					System.out.println(bp+" "+fp);
				}
			}
		}
	}
}*/