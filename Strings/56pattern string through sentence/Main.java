/*56. Write a Program to print to the given String characters as shown in example? 
Ex:- Input:- I am preparing myself for MNC’s and Product based companies. 
Output:- I 
am 
pre 
pari 
ngmys 
elffor 
MNC’san 
dProduct 
basedcomp 
anies.*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		String s = sc.nextLine();
		s = s.replace(" ", "");
		
		int i = 0;
		int len = 1;
		
		while(i < s.length()){
		    if(i + len > s.length()){
		        System.out.println(s.substring(i));
		        break;
		    }
		    
		    System.out.println(s.substring(i, i + len));
		    
		    i = i + len;
		    len++;
		}
	}
}
/*class Main {
    public static void main(String[] args) {
        String text = "Programming";
        int k = 0; // Current character index
        int rowSize = 1; // How many characters to print in the current row

        while (k < text.length()) {
            // Print 'rowSize' number of characters
            for (int i = 0; i < rowSize && k < text.length(); i++) {
                System.out.print(text.charAt(k));
                k++;
            }
            System.out.println(); // Jump to next line
            rowSize++; // Increase the number of characters for the next row
        }
    }
}*/