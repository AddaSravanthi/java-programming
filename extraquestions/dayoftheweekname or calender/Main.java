import java.util.Scanner;
class Main
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int d=s.nextInt();
        int m=s.nextInt();
        int y=s.nextInt();
        int days=0;
        for(int i=1;i<y;i++)
        {
            if((i%4==0 && i %100!=0) || i%400==0)
            {
                days=days+366;
            }
            else{
                days=days+365;
            }
        }
        int monthdays[]={31,28,31,30,31,30,31,31,30,31,30,31};
        if(y%400==0 ||( y%4==0 && y%100!=0))
        {
            monthdays[1]=29;
        }
        for(int i=0;i<m-1;i++)
        {
            days=days+monthdays[i];
        }
        days=days+d;
        int r=days%7;
        if(r==0)
        {
            System.out.println("Sunday");
        }
        else if(r==1)
        {
            System.out.println("Monday");
        }
        else if(r==2)
        {
            System.out.println("Tuesday");
        }
        else if(r==3)
        {
            System.out.println("Wednesday");
        }
        else if(r==4)
        {
            System.out.println("Thursday");
        }
        else if(r==5)
        {
            System.out.println("Friday");
        }
        else 
        {
            System.out.println("Saturday");
        }
        
    }
}