/*Add arraylist into another arraylist*/
import java.util.*;
class A
{
    public static void main(String[] args)
    {
        ArrayList<ArrayList<Integer>> a = new ArrayList<>();
        ArrayList<Integer> row1 = new ArrayList<>();
        row1.add(10);
        row1.add(20);
        a.add(row1);
        ArrayList<Integer> row2 = new ArrayList<>();
        row2.add(1);
        row2.add(0);
        row2.add(110);
        row2.add(290);
        a.add(row2);
        System.out.println(a);
    }
}