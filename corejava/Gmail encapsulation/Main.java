/*Create a Java application where we have a Gmail class which contains
private fields such as email, password, and mobile number. These fields 
should be initialize using constructor injection, along with setter and 
getter methods. We also have another class named User which contains a
private Gmail object initialize through constructor injection. The User
class should include a nonstatic method called update, in which the user
is asked to enter a mobile number. If the entered mobile number is valid 
and matches the registered mobile number, the password should be updated; 
otherwise, raise a User defined exception with the message, 
'Mobile Number is incorrect, you're not allowed to update password'.*/
import java.util.Scanner;
class Myexception extends Exception
{
    Myexception(String msg)
    {
        super(msg);
    }
}
class Gmail
{
    private String email;
    private String password;
    private long mobile;
    Gmail(String email,String password,long mobile)
    {
        this.email=email;
        this.password=password;
        this.mobile=mobile;
    }
    void setpass(String password)
    {
        this.password=password;
    }
    String getemail()
    {
        return email;
    }
    String getpass()
    {
        return password;
    }
    long getNumber()
    {
        return mobile;
    }
}
class User{
    static Scanner s=new Scanner(System.in);
    private Gmail g;
    User(Gmail g)
    {
        this.g=g;
    }
    void update()
    {
        try{
        System.out.println("Enter your mobilenumber:");
        long num=s.nextLong();
        if(num==g.getNumber())
        {
           System.out.println("Enter your new pass:");
           String pass=s.next();
           g.setpass(pass);
           System.out.println("Password updated successfully");
        }
        else{
            throw new Myexception("Mobile Number is incorrect, you're not"+
            "allowed to update password");
        }
        }
        catch(Myexception e)
        {
            System.out.println(e);
        }
    }
}
class Main
{
    public static void main(String args[])
    {
        Scanner s=User.s;
        Gmail g=new Gmail("sravanthi","Sravs@123",6305509225L);
        User u=new User(g);
        u.update();
    }
}