/*Create a Java application where we have to deals with any 4 Exceptions
by using single try block and single catch block with all respective 
exception narnes in catch block.*/
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        try {
            int n=s.nextInt();
            int a = 10 / n;  // ArithmeticException

            int arr[] = {10,20,30,40};
            System.out.println(arr[n]);  // ArrayIndexOutOfBoundsException

            String sa = null;
            System.out.println(sa.length()); // NullPointerException

            int num = Integer.parseInt(s.next()); // NumberFormatException

        } catch (ArithmeticException  | ArrayIndexOutOfBoundsException  | NullPointerException  | NumberFormatException e) {
            System.out.println(e);
        }
    }
}