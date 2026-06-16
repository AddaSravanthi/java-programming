//54. Write a Program to print all the words in a given two Strings in sorted order? 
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
		    for(int j = i + 1; j < words.length; j++){
		        
		        if(words[i].compareToIgnoreCase(words[j]) > 0){
		            String temp = words[i];
		            words[i] = words[j];
		            words[j] = temp;
		        }
		    }
		}
		for(int i = 0; i < words.length; i++){
		    System.out.println(words[i]);
		}
	}
}
