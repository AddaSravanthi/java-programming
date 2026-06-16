/*valid aadhar number or not*/
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        int n=x.length();
        int c=0;
        if(n==12 || n==14)
        {
            if(n==14)
            {
                for(int i=0;i<n;i++)
                {
                    char ch=x.charAt(i);
                    if(i==0 &&(ch>='1' && ch<='9'))
                        c++;
                    else if((i==4 || i==9) && ch==' ')
                        c++;
                    else if((i!=4 && i!=9 && i!=0) && (ch>='0' && ch<='9'))
                        c++;
                    else
                        break;
                }
            }
            else
            {
                for(int i=0;i<n;i++)
                {
                    char ch=x.charAt(i);
                    if(i==0 &&(ch>='1' && ch<='9'))
                        c++;
                    else if(i!=0 && (ch>='0' && ch<='9'))
                        c++;
                    else
                        break;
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
        else
        {
            System.out.println("invalid input");
        }
    }
}