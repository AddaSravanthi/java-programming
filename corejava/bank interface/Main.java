/*Create a Java Application with a class Bank' having a private field balance initialized with
5000 rupees and a private variable pin initialized with 2345. Then create a Method withdraw with
a parameter to take withdrawal Amount as input and returns nothing. Create a class User with a 
static method that takes a pin as parameter and returns a Boolean value. Then invoke this login
method under main method of class Test. Provide pin to login method dynamically. If the entered 
pin matches with Bank pin, then retum true else return false. If login method returns true,
then invoke the withdraw method under main method to withdraw 6000 rupees (This calling must
throw Insuffient FundsException with a message 'you have less balance to withdraw. Then again
Invoke withdraw method to withdraw 4000 rupees (This calling must give result "withdraw success" 
and must print remaining balance 1000) else print user-friendly message "Incorrect pin".*/
import java.util.*;
class Insuffient extends Exception
{
    Insuffient(String msg)
    {
        super(msg);
    }
}
class Bank{
    private int balance=5000;
    private int pin=2345;
    int getPin()
    {
        return pin;
    }
    void withdraw(int amt) throws Insuffient
    {

            if(amt<=balance)
            {
                balance=balance-amt;
                System.out.print(balance);
            }
            else{
                throw new Insuffient("Insuffient funds");
            }
        
        
    }
}
class User
{
    static boolean login(Bank b,int pin)
    {
        if(b.getPin()==pin)
        {
            return true;
        }
        else{
            return false;
        }
    }
}
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        Bank b=new Bank();
        int n=s.nextInt();
        if(User.login(b,n))
        {
            System.out.print("success");
            try
            {
             b.withdraw(6000);
            }
            catch(Insuffient e)
            {
                System.out.println(e);
            }
            try 
            {
                
                b.withdraw(4000);
            } 
            catch (Insuffient e)
            {
                System.out.println(e.getMessage());
            }
        }
        else{
            System.out.println("Incorrect pin");
        }
        
    }
}
