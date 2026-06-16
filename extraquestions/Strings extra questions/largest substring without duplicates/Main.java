import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        int n = a.length();

        int max = 0;
        String r = "";

        for (int i = 0; i < n; i++) 
        {
            for (int j = i; j < n; j++) 
            {

                String x = a.substring(i, j + 1);
                boolean valid = true;

                for (int k = 0; k < x.length(); k++)
                {
                    int s = 0;

                    for (int l = k; l >= 0; l--)
                    {
                        if (x.charAt(k) == x.charAt(l))
                        {
                            s++;
                        }
                    }

                    if (s > 1) {
                        valid = false;
                        break;
                    }
                }

                if (valid && x.length() > max) {
                    max = x.length();
                    r = x;
                }
            }
        }

        System.out.println(r);
    }
}

