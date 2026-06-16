/*10.	Find the smallest permutation number of a given number ?
Ex:- Input:- 250			output:- 205
Ex:- Input:- 251			output:- 125
Ex:- Input:- 2814851		output:- 1124588
*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int t=n;
		int count =0;
		while(t!=0){
		    count++;
		    t = t/10;
		}
		int a[] = new int[count];
		t=n;
		int d=0;
		while(t!=0){
		    a[d++] = t%10;
		    t = t/10;
		}
		Arrays.sort(a);
		if(a[0]==0){
		    for(int i=1;i<count;i++){
		        if(a[i]!=0){
		            int temp = a[0];
		            a[0] = a[i];
		            a[i] = temp;
		            break;
		        }
		    }
		}
		for(int i=0;i<count;i++)
		    System.out.print(a[i]);
	}
}