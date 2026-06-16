//44. Write a program to print the words and count of the duplicate words in a given String?  
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		String n[] = a.split(" ");
		for(int i=0;i<n.length;i++){
		    int c=0;
		    for(int j=0;j<n.length;j++)
		    {
		   
		      if(n[i].equalsIgnoreCase(n[j]))
		            c++;
		    }
		    int s=0;
		    for(int j=i-1;j>=0;j--){
		   
		      if(n[i].equalsIgnoreCase(n[j]))
		            s++;
		    }
		    
		    if(s==0 && c>=2){
		      	System.out.println(n[i]+" "+c);
		    }
		   /* if(c>1)
		    {
		        System.out.print(n[i]+" "+c);
		        break;
		    }*/
		   
		    
		}
	
		
	}
}