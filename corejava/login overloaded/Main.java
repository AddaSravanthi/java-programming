/*one class Gmail which contains private fields like username, email, password and mobile 
number provide setter and constructor injection for this variables we also have another 
class user where we have 2 overloaded methods for login functionality login with mobile 
as parameter and login with email as parameter user has to provide details while creating
the object in Gmail class(signup) and the user should be able to login either through mobile 
or email as per user choice invoke any one login methods under main method by providing 
dynamic inputs.*/
import java.util.Scanner;
class Gmail
{
    private String username;
    private String email;
    private String password;
    private long number;
    Gmail(String username,String email,String password,long number)
    {
        this.username=username;
        this.password=password;
        this.email=email;
        this.number=number;
    }
    String getname()
    {
        return username;
    }
    String getpass()
    {
        return password;
    }
    String getemail()
    {
        return email;
    }
    long getnum()
    {
        return number;
    }
}
class User
{
    Gmail g;
    User(Gmail g)
    {
        this.g=g;
    }
    
    void login(String email,String password)
    {
        if((email.equals(g.getemail()))&&(password.equals(g.getpass())))
        {
            System.out.println("Login succesful througth email");
        }
        else{
            System.out.println("Invalid credentials");
        }
    }
    void login(long number,String password)
    {
        if((number==g.getnum())&&(password.equals(g.getpass())))
        {
            System.out.println("Login succesful througth number");
        }
        else{
            System.out.println("Invalid credentials");
        }
    }
}
class Main
{
   public static void main(String args[])
   {
       Scanner s=new Scanner(System.in);
       Gmail g=new Gmail(s.next(),s.next(),s.next(),s.nextLong());
       User u=new User(g);
       System.out.println("enter your chioce \n1.email\n2.number");
       int n=s.nextInt();
       if(n==1)
       {
           u.login(s.next(),s.next());
       }
       else if(n==2)
       {
           u.login(s.nextLong(),s.next());
       }
       else{
           System.out.println("Invalid");
           main(null);
       }
   }
}