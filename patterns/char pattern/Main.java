import java.util.*;

class Main {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n == 0){
            System.out.println("ZERO");
            return;
        }
        if(n < 0){
            System.out.println("Invalid Input");
            return;
        }

        char ch = 'a';

        for(int i = 1; i <= n; i++){

            for(int j = 1; j <= n - i; j++){
                System.out.print(" ");
            }

            for(int j = 1; j <= i; j++)
            {
                if(ch <= 'z')
                {
                    System.out.print(ch + " ");
                    ch++;
                }
                else {
                    System.out.print("* ");
                }
            }

            System.out.println();
        }
    }
}