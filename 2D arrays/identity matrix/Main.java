/*Input: {{7,0,0},{0,7,0},{0,0,7}} output: 7-Identity matrix

*/import java.util.*;

class Main {
    public static void main(String args[]) {

        Scanner s = new Scanner(System.in);

        int r = s.nextInt();
        int c = s.nextInt();

        int a[][] = new int[r][c];

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                a[i][j] = s.nextInt();
            }
        }

        boolean b = true;

        if(r != c) {
            b = false;
        }
        int d = a[0][0];

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                if(i == j) {
                    if(a[i][j] != d) {
                        b = false;
                    }
                }
                else {
                    if(a[i][j] != 0) {
                        b = false;
                    }
                }
            }
        }

        if(b == true) {
            System.out.print(d + "-Identity Matrix");
        }
        else {
            System.out.print("Not Identity Matrix");
        }
    }
}