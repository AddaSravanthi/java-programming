import java.util.Scanner;
class Main
{
    public static void main(String args[])
   {
       int n,rem,arm=0,c;
       Scanner s= new Scanner(System.in);
       System.out.println("enter a number ");
          n=s.nextInt();
          c=n;
          while(n>0)
          {
              rem=n%10;
              arm=(rem*rem*rem)+arm;
              n=n/10;
             
          }
          if(c==arm)
          System.out.println("is an Armstrong number");
          else
          System.out.println("is not an Armstrong number");
   }
}
