import java.util.*;

class Main
{
    // Sort letters in a word
    static String sortWord(String s)
    {
        char ch[] = s.toCharArray();

        Arrays.sort(ch);

        return new String(ch);
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        String a[] = new String[n];

        for(int i = 0; i < n; i++)
        {
            a[i] = sc.next();
        }

        boolean b[] = new boolean[n];

        for(int i = 0; i < n; i++)
        {
            if(b[i] == false)
            {
                String x = sortWord(a[i]);

                System.out.print("[");
                
                for(int j = i; j < n; j++)
                {
                    String y = sortWord(a[j]);

                    if(x.equals(y))
                    {
                        System.out.print(a[j] + " ");

                        b[j] = true;
                    }
                }

                System.out.print("]");
            }
        }
    }
}