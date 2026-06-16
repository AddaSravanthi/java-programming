/*Given n pairs of (character, integer), print each unique character along with
the sum of its associated integers.5
i/p:a 10
b 20
a 5
c 7
b 3
o/p:a,15
b,23
c,7*/
public class Main
{
	public static void main(String[] args) 
	{
	    java.util.Scanner sc=new java.util.Scanner(System.in);
	    int n=sc.nextInt();
		char c[]=new char[n];
		int in[]=new int[n];
		for(int i=0;i<n;i++)
		{
		    c[i]=sc.next().charAt(0);
		    in[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++)
		{
		    int sum=0,u=0,d=0;
		    for(int j=i;j<n;j++)
		    {
		        if(c[i]==c[j])
		        {
		            sum=sum+in[j];
		            u++;
		        }
		    }
		    for(int j=0;j<n;j++)
		    {
		        if(c[i]==c[j])
		        {
		            d++;
		        }
		    }
		    if(u==d)
		    System.out.println(c[i]+","+sum);
		}
	}
}