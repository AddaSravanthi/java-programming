//49. Write a program to print the “N” number of time repeated word in a given string? 
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		int m = sc.nextInt();
		String n[] = a.split(" ");
		for(int i=0;i<n.length;i++){
		    int c=0;
		    for(int j=0;j<n.length;j++){
		        if(n[i].equalsIgnoreCase(n[j]))
		            c++;
		    }
		    int s=0;
		    for(int j=i-1;j>=0;j--){
		        if(n[i].equalsIgnoreCase(n[j]))
		            s++;
		    }
		    if(s==0 && c==m)
		         System.out.println(n[i]);
		}
	}
}
