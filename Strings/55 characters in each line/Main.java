//55. Write a Program to print to the given String as three characters in each line? 
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String s = sc.nextLine();
		s = s.replace(" ", "");   
		
		for(int i = 0; i < s.length(); i += 3){
		   
		    if(i + 3 > s.length()){
		        System.out.println(s.substring(i));
		    }
		    else{
		        System.out.println(s.substring(i, i + 3));
		    }
		}
	}
}
