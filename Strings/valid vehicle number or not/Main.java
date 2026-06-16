/*valid vehicle number or not*/
//AP09AB1234 or AP 09 AB 1234
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        int n=x.length();
        int c=0;
        if(n==10 || n==13)
        {
            if(n==10)
            {
                for(int i=0;i<n;i++)
                {
                    char ch=x.charAt(i);
                    if((i==0 || i==1 || i==4 || i==5) && (ch>='A' && ch<='Z'))
                    {
                        c++;
                    }
                    else if((i==2 || i==3 || i>=6 && i<=9) && (ch>='0' && ch<='9'))
                    {
                        c++;
                    }
                    else{
                        break;
                    }
                }
                
            }
            else
            {
              for(int i=0;i<n;i++)
                {
                    char ch=x.charAt(i);
                    if((i==0 || i==1 || i==6 || i==7) && (ch>='A' && ch<='Z'))
                    {
                        c++;
                    }
                    else if((i==2 || i==5 || i==8) && (ch==' '))
                    {
                        c++;
                    }
                    else if((i==4 || i==3 || i>=9 && i<=12) && (ch>='0' && ch<='9'))
                    {
                        c++;
                    }
                    else{
                        break;
                    }
                }  
            }
            if(c==n)
            {
                System.out.print("valid");
            }
            else{
                System.out.print("invalid");
            }
        }
        else{
            System.out.print("invalid input");
        }
    }
}