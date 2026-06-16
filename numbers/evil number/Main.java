import java.util.Scanner;
class Main
{
	public static void main(String[]args)
	{
		//write your code here.
		Scanner s=new Scanner(System.in);
		int dec=Math.abs(s.nextInt());
		if(dec==0)
		{
		    System.out.print("Zero");
		}
		else
		{
		    String bin="";
		    while(dec!=0)
		    {
		        int r=dec%2;
		        bin=r+bin;
		        dec=dec/2;
		    }
		    System.out.print(bin);
		    int d=0;
		    for(int i=bin.length()-1;i>=0;i--)
		    {
		        char ch=bin.charAt(i);
		        if(ch=='1')
		        {
		            d++;
		        }
		    }
		    if(d%2==0)
		    {
		        System.out.print("evil number");
		    }
		    else
		    {
		        System.out.print("odisos number");
		    }
		}
		
	}
}