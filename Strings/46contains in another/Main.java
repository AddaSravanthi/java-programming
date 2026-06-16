//46. Write a program to find the given substring is there are not in a given String? 
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		String b = sc.nextLine();
		
		if(a.contains(b))
		    System.out.println("Yes");
		else
		    System.out.println("No");
	}
}