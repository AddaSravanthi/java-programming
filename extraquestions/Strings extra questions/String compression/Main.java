/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		String s = "aaaaaaaaaaaabbbcc";
		HashMap<Character, Integer> hm = new HashMap<>();
		for(int i =0; i<s.length(); i++){
		    char ch = s.charAt(i);
		    hm.put(ch,hm.getOrDefault(ch, 0)+1);   
		}
		String c="";
		String d="";
		for(Map.Entry<Character, Integer> e :hm.entrySet()){
		    System.out.print(e.getKey()+""+e.getValue());
		    c=c+String.valueOf(e.getKey());
		    d=d+String.valueOf(e.getValue());
		}
		System.out.print(c.length()+d.length());
		
		
		//System.out.print(hm);
		
	}
}