//51. Write a Program to print the common words in a given two Strings? 
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		String b = sc.nextLine();
		String n[] = a.split(" ");
		String m[] = b.split(" ");
		for(int i=0;i<n.length;i++){
		    for(int j=0;j<m.length;j++){
		        if(n[i].equalsIgnoreCase(m[j])){
		            System.out.println(n[i]+" ");
		            m[j]=null;
		            break;
		        }
		            
		    }
		}
	}
}