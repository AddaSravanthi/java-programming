import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int c=0;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i;j++)
            {
                c++;
                int sq=c*c;
                if(sq>=1&&sq<=9)
                {
                    System.out.print("00"+sq+" ");
                }
                else if(sq>=10 && sq<99)
                {
                    System.out.print("0"+sq+" ");
                }
                else{
                    System.out.print(sq+" ");
                }
            }
            System.out.println();
        }
    }
}