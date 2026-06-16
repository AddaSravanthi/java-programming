//53. Write a Program to print all the words in a given two Strings by one time only? 
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String a = sc.nextLine();
		String b = sc.nextLine();
		
		String all = a + " " + b;
		String words[] = all.split(" ");
		
		for(int i = 0; i < words.length; i++){
		    int z = 0;  
		    for(int j = 0; j < i; j++)
		    {
		        if(words[i].equalsIgnoreCase(words[j]))
		        {
		            z = 1;
		            break;
		        }
		    }
		    
		    if(z == 0){
		        System.out.println(words[i]);
		    }
		}
	}
}
