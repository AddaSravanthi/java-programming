//50. Write a program to print all characters in alphabetical order in a given string with repetition?
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		a=a.replace(" ","");
		char ch[] = a.toCharArray();
		for(int i=0;i<ch.length;i++){
		    for(int j=i+1;j<ch.length;j++){
		        if(ch[i]>ch[j]){
		            char t = ch[i];
		            ch[i] = ch[j];
		            ch[j] = t;
		        }
		    }
		}
		for(int i=0;i<ch.length;i++)
		{
		System.out.print(ch[i]);
		}
		//System.out.println(Arrays.toString(ch));
	}
}
