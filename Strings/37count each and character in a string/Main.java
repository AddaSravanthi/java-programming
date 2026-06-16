/* Write a program to find the count of a each and every character in a given String? */

import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		char n[] = a.toCharArray();
		for(int i=0;i<n.length;i++){
		    int c=0;
		    for(int j=0;j<n.length;j++){
		        if(n[i]==n[j])
		            c++;
		    }
		    int s=0;
		    for(int j=i;j>=0;j--){
		        if(n[i]==n[j])
		            s++;
		    }
		    if(s==1)
		         System.out.println(n[i]+" "+c);
		}
	}
}