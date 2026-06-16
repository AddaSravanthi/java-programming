//sum of numbers in a given string
import java.util.*;

class Main{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int sum = 0;
        String k = "";
        int count = 0;

        for(char ch : s.toCharArray())
        {

            if((ch>='0'&&ch<='9') || (ch=='-' && k.isEmpty()))
            {
                k += ch;
            }
            else
            {

                if(!k.isEmpty() && !k.equals("-"))
                {

                    int n = Integer.parseInt(k);

                    if(count > 0)
                    {
                        if(n < 0)
                            System.out.print(" + -");
                        else
                            System.out.print(" + ");
                    }

                    System.out.print(Math.abs(n));

                    sum += n;
                    count++;
                }

                k="";
            }
        }

        // last number check
        if(!k.isEmpty() && !k.equals("-"))
        {
            int n = Integer.parseInt(k);

            if(count > 0)
            {
                if(n < 0)
                    System.out.print(" - ");
                else
                    System.out.print(" + ");
            }

            System.out.print(Math.abs(n));

            sum += n;
            count++;
        }

        // No numbers case
        if(count == 0){
            System.out.println("No Numbers Found");
        }
        else{
            System.out.println(" = " + sum);
        }
    }
}