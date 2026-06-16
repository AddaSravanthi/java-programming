import java.util.Scanner;
class Main
{
	static int isFib(int n)
    {
    int a = 0, b = 1;

    for(int i = 1; i < n; i++)
    {
        int c = a + b;
        a = b;
        b = c;
    }

    return a;
    }
    
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int k=1;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(isFib(k)+" ");
				
				k++;
			}
			System.out.println();
		}
	}
}