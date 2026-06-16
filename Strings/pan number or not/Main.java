/*valid pancard number or not*/
import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        int n=x.length();
        int c=0;
        if(n==10)
        {
           for(int i=0;i<n;i++)
           {
               char ch=x.charAt(i);
               if((i<=2 || i==4 || i==9)&&(ch>='A' && ch<='Z'))
               {
                   c++;
               }
               else if(i==3 && (ch=='P' || ch=='C' || ch=='F' || ch=='A' || ch=='H' || ch=='T'))
               {
                  c++; 
               }
               else if((i>=5 && i<=8) && (ch>='0' && ch<='9'))
               {
                   c++;
               }
               else 
                break;
               
            }
            if(c==10)
            {
                System.out.print("valid");
            }
            else{
                System.out.print("invalid");
            }
        }
        else{
            System.out.print("Invalid input");
        }
    }
}
/*import java.util.*;
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        String x=s.nextLine();
        int n=x.length();
        int c=0;

        if(n==10)
        {
           for(int i=0;i<n;i++)
           {
               char ch=x.charAt(i);

               // First 5 characters → letters
               if((i>=0 && i<=4) && (ch>='A' && ch<='Z'))
               {
                   c++;
               }
               // 4th character (index 3) → specific letters
               else if(i==3 && (ch=='P' || ch=='C' || ch=='F' || ch=='A' || ch=='H' || ch=='T'))
               {
                   c++; 
               }
               // Next 4 → digits
               else if((i>=5 && i<=8) && (ch>='0' && ch<='9'))
               {
                   c++;
               }
               // Last → letter
               else if(i==9 && (ch>='A' && ch<='Z'))
               {
                   c++;
               }
               else 
                break;
           }

            if(c==10)
            {
                System.out.print("valid");
            }
            else{
                System.out.print("invalid");
            }
        }
        else{
            System.out.print("Invalid input");
        }
    }
}*/