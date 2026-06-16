//47. Write a program to print the all words in decreasing order(word size) of a Given String? 
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    String a = sc.nextLine();
	    String n[] = a.split(" ");
	    for(int i=0;i<n.length;i++){
	        for(int j=i+1;j<n.length;j++){
	            if(n[i].length()<n[j].length()){
	                String t = n[i];
	                n[i] = n[j];
	                n[j] = t;
	                
	            }
	        }
	    }
	    for(int i=0;i<n.length;i++)
	        System.out.println(n[i]);
	}
} 
