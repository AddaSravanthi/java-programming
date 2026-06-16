//45. Write a program to print the all substrings in a given string? 
//Input: java 
//Output: j, ja, jav, java, a, av, ava, v, va, a  
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.next();
		int n = a.length();
		for(int i=0;i<n;i++){
		    for(int j=i;j<n;j++){
		        String x = a.substring(i,j+1);
		        System.out.println(x);
		    }
		}
	
		
	}
}
