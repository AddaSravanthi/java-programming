/*Write a program to print the all given words in reverse without changing words positions? 
Input: to print the all given words 
Output: ot tnirp eht lla nevig sdrow */
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String x = sc.nextLine();
		String n[] = x.split(" ");
		for(int i=0;i<n.length;i++){
		    String w = n[i];
		    String r = "";
		    for(int j=w.length()-1;j>=0;j--){
		        r = r+ w.charAt(j);
		    }
		    System.out.print(r+" ");
		}
	}
}
