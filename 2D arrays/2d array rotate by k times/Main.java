/*Write a program to print a 2D matrix of size R × C containing integers. Your task is to rotate the outer boundary (border elements) of the matrix in a clockwise direction by K steps.

Only the elements on the border should be rotated, while the inner elements (if any) must remain unchanged.


Constraints:
Input:       First Line of Input consists of Integer Value of no of Rows - 'R'.

                 Second Line of Input consists of Integer Value of no of Columns - 'C'.

                  Third Line consists of R × C Integer Array Elements.

                  Fourth Line consists of Key value 'K' (number of rotations) and it must be greater than Zero, else print "Invalid Element".

                  Given row and column sizes must be greater than 1 or else print the respective invalid outputs.

                  If invalid because of row size then print "Invalid row Size.", or if invalid because of column size then print "Invalid column Size." 

                  if both are not greater than one then print "Both row and column Sizes are Invalid."

Output:     print the 2D array matrix after all the rotations.


Example:
Input 1 :     3  3

                   1 2 3

                   4 5 6

                   7 8 9

                   1

Output 1:   4 1 2

                  7 5 3

                  8 9 6

 Input 2:    3 4
                  1 2 3 10
                  4 5 6 11
                  7 8 9 12
                  3

Output 2:   8 7 4 1 
                  9 5 6 2 
                  12 11 10 3 


Explanation:
Input 1 :     3  3

                   1 2 3

                   4 5 6

                   7 8 9

                   1

you are given this 2d array you have to rotate the border elements in clock-wise direction and rest elements should be in same positions

1 → 2 → 3                  4 → 1 → 2
↑       ↓                 ↑         ↓
4        6     -->       7            3
↑       ↓                 ↑           ↓ 
7 ← 8 ← 9                  8 ← 9 ← 6 

Output 1:   4 1 2
                  7 5 3
                  8 9 6*/
                  import java.util.*;
class Main{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();
        if(r<=1 && c<=1){
            System.out.println("Both row and column Sizes are Invalid.");
            return;
        }
        if(r<=1){
            System.out.println("Invalid row Size.");
            return;
        }
        if(c<=1){
            System.out.println("Invalid column Size.");
            return;
        }
        
        int a[][] = new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                a[i][j]=sc.nextInt();
            }
        }
        int k = sc.nextInt();
        if(k<=0){
            System.out.println("Invalid Element");
            return;
        }
        LinkedList<Integer> ll = new LinkedList<>();
        for(int i=0;i<c;i++) ll.add(a[0][i]);
        for(int i=1;i<r;i++) ll.add(a[i][c-1]);
        for(int i=c-2;i>=0;i--) ll.add(a[r-1][i]);
        for(int i=r-2;i>=1;i--) ll.add(a[i][0]);
        for(int i=1;i<=k;i++){
            ll.push(ll.remove(ll.size()-1));
        }
        int in=0;
        for(int i=0;i<c;i++) a[0][i]=ll.get(in++);
        for(int i=1;i<r;i++) a[i][c-1]=ll.get(in++);
        for(int i=c-2;i>=0;i--) a[r-1][i]=ll.get(in++);
        for(int i=r-2;i>=1;i--) a[i][0]=ll.get(in++);
        
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
}