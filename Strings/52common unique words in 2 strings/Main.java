//52. Write a Program to print the common Unique words in a given two Strings? 
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		String b = sc.nextLine();
		String n[] = a.split(" ");
		String m[] = b.split(" ");
		for(int i=0;i<n.length;i++)
		{
		    int s=0;
		    for(int j=i;j>=0;j--)
		    {
		        if(n[i].equalsIgnoreCase(n[j]))
		            s++;
		    }
		    boolean b1 = false;
		    for(int j=0;j<m.length;j++)
		    {
		        if(n[i].equalsIgnoreCase(m[j]))
		        {
		            b1 = true;
		            break;
		        }
		            
		    }
		    if(s==1 && b1){
		        System.out.println(n[i]);
		    }
		}
		
	}
}

