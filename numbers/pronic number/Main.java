/*pronic number*/
import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int c=0;
        for(int i=1;i<=n;i++)
        {
            if(i*(i+1)==n)
            {
                c++;
            }
            
        }
        if(c==1)
        {
            System.out.print(n+" is a pronic number.");
        }
        else{
            System.out.print("not");
        }
    }
}