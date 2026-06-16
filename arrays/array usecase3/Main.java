/*3.	Input: 84, Output: {1,0,1,0,1,0,0}. Decimal to Binary conversion*/
import java.util.*;

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int bin[] = new int[n]; 
        int d = 0;
        while(n > 0)
        {
            bin[d++] = n % 2;
            n = n / 2;
        }
        for(int i =  d- 1; i >= 0; i--)
        {
            if(i==d-1)
            System.out.print(bin[i]);
            else
            System.out.print(","+bin[i]);
        }
    }
}