import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		ArrayList<ArrayList<Integer>> al=new ArrayList<>();
		ArrayList<Integer> a=new ArrayList();
		ArrayList<Integer> b=new ArrayList();
		int n=s.nextInt();
		for(int i=0;i<n;i++)
		{
		    a.add(s.nextInt());
		}
		al.add(a);
		for(int i=0;i<n;i++)
		{
		    b.add(s.nextInt());
		}
		al.add(b);
		System.out.print(al+" ");
	}
}
