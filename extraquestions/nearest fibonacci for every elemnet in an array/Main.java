import java.util.Scanner;

class Main {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=s.nextInt();
        }

        for (int i = 0; i < n; i++) {
            int num = arr[i];

            if (num == 0) {
                System.out.println(1);
                continue;
            }
            if(num==1)
            {
                System.out.println(0+" "+1);
                continue;
            }

            int a = 0, b = 1;
            while (b < num) {
                int c = a + b;
                a = b;
                b = c;
            }
            if (num == b) {
                b = a + b;   
            }

            if ((num - a) < (b - num)) {
                System.out.println(a);
            } else if ((num - a) > (b - num)) {
                System.out.println(b);
            } else {
                System.out.println(a + " " + b);
            }
        }
    }
}