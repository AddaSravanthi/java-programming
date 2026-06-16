/*11.	Print the every Digit for Digit times in a increasing order of Digits in a given number?
Ex:- Input:- 250		output:- 2255555
Ex:- Input:- 251		output:- 12255555
Ex:- Input:- 4352		output:- 22333444455555
*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int count= 0;
	    String m="";
		while(n!=0){
		    int r = n%10;
		    for(int i=1;i<=r;i++){
		        m=r+m;
		        //System.out.print(r);
		    }
		    n=n/10;
		    
		}
		char arr[] = m.toCharArray();  
        Arrays.sort(arr);              
        String sorted = new String(arr); 
        System.out.println(sorted);
		//System.out.print(m);
		System.out.println(String.valueOf(arr));
	}
}
 