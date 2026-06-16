public class Main {
    public static void main(String[] args) {
        int n = 5;
        int num = 1;

        for (int i = 1; i <= n; i++) {

            if (i % 2 == 1) {
                for (int j = 1; j <= n; j++) {
                    if(num<=9)
                    {
                    System.out.print(num++ + "  ");
                    }
                    else{
                        System.out.print(num+++" ");
                    }
                }
            } else {
                int temp = num + n - 1;
                for (int j = 1; j <= n; j++) {
                    if(temp<=9)
                    {
                    System.out.print(temp-- + "  ");
                    }
                    else{
                        System.out.print(temp--+" ");
                    }

                }
                num += n;
            }

            System.out.println();
        }
    }
}