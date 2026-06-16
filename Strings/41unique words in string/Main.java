/*41. Write a program to print the unique words in a given string? */
import java.util.*;
public class Main
{
	public static void main(String[] args)
	 {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		String n[] = a.split(" ");
		String val = "";
		for(int i=0;i<n.length;i++){
		    int c=0;
		    for(int j=0;j<n.length;j++){
		   
		      if(n[i].equalsIgnoreCase(n[j]))
		            c++;
		    }
		    if(c==1){
		        System.out.println(n[i]);
		    }
		   
		    
		}
		
	}
}
