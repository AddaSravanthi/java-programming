/*print max words in a given string*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		String n[] = a.split(" ");
		int max=0;
		String e="";
		for(int i=0;i<n.length;i++)
		{
		    int c=0;
		    for(int j=0;j<n.length;j++)
		    {
		        if(n[i].equalsIgnoreCase(n[j]))
		            c++;
		    }
		    if(c>max)
		    {
		        max=c;
		        e=n[i];
		    }
		    
		}
		System.out.println(e+" "+max);
	}
}