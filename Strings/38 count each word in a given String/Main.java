/* Write a program to find the count of a each and every word in a given String? */
/*import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String a = sc.nextLine();
		String n[] = a.split(" ");
		for(int i=0;i<n.length;i++){
		    int c=0;
		    for(int j=0;j<n.length;j++){
		        if(n[i].equalsIgnoreCase(n[j]))
		            c++;
		    }
		    int s=0;
		    for(int j=i;j>=0;j--){
		        if(n[i].equalsIgnoreCase(n[j]))
		            s++;
		    }
		    if(s==1)
		         System.out.println(n[i]+" "+c);
		}
	}
}*/
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();

        String n[] = a.split(" ");

        for (int i = 0; i < n.length; i++) {

            int c = 0;

            // count frequency
            for (int j = 0; j < n.length; j++) {
                if (n[i].equalsIgnoreCase(n[j])) {
                    c++;
                }
            }

            // check if already printed
            boolean alreadyPrinted = false;
            for (int k = 0; k < i; k++) {
                if (n[i].equalsIgnoreCase(n[k])) {
                    alreadyPrinted = true;
                    break;
                }
            }

            if (!alreadyPrinted) {
                System.out.println(n[i] + " " + c);
            }
        }
    }
}