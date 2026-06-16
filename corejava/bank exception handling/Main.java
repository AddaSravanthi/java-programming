/*1. Create a Jave Application where we have to create one custom defined exception like 
InvalidTransaction and a concrete class like Bank, it contains variables like balance as
double Datatype and value as zero the we have to create a non-static method like Deposit
having parameter as double then we have to create custom defined thread like Customer then 
we need to allow five customers to deposit respective amount as individual transactions by
invoking deposit method under run method then we have to invoke run through start method 
under main of class Test.

Note: For every transaction we have to display the respective transaction amount, 
current balance and available balance and then after completion of all transactions 
we have to display Total available balance and if we deposit invalid amount like 
either zero or negative amount then we have to raise the exception like InvalidTransaction.
and provide respect user friendly error message*/
import java.util.*;
class InvalidTransaction extends Exception{
    InvalidTransaction(String msg)
    {
        super(msg);
    }
}
class Bank{
    double balance=0;
    synchronized void deposit(int amount)
    {
        try
        {
        if(amount<=0)
        {
           throw new InvalidTransaction("cvbnm,rtyui............"); 
        }
        else
        {
            System.out.println("current balance:"+balance);
            balance=balance+amount;
            System.out.println(balance);
            
        }
        }
        catch(InvalidTransaction e)
        {
            System.out.println(e);
        }
    }
}
class Customer extends Thread{
    Bank b;
    int amount;
    Customer(Bank b,int amount)
    {
        this.b=b;
        this.amount=amount;
    }
    public void run()
    {
    
            b.deposit(amount);
        
        
    }
}
class Main{
    public static void main(String args[]) throws InterruptedException
    {
        Bank b=new Bank();
        Customer c1=new Customer(b,1000);
        Customer c2=new Customer(b,2000);
        Customer c3=new Customer(b,-1000);
        Customer c4=new Customer(b,1000);
        Customer c5=new Customer(b,-1000);
        c1.start();
        c1.join();
        c2.start();
        c2.join();
        c3.start();
        c3.join();
        c4.start();
        c4.join();
        c5.start();
        System.out.println(b.balance);
        
        
    }
}