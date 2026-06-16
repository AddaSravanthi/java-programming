//43. Write a program to print the largest Unique word in a given String 
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		String n[] = a.split(" ");
		int max = Integer.MIN_VALUE;
		String val = "";
		for(int i=0;i<n.length;i++)
		{
		    int c=0;
		    for(int j=0;j<n.length;j++)
		    {
		   
		      if(n[i].equalsIgnoreCase(n[j]))
		            c++;
		    }
		    if(c==1 && n[i].length()>max){
		       max = n[i].length();
		       val = n[i];
		    }
		   
		    
		}
		System.out.println(val);
		
	}
}
