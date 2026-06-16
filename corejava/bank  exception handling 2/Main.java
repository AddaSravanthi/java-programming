/*Create a java application where we have class like bank contains balance and need
to perform deposit and withdraw operations using two user defined threads while performing 
withdraw operation if the withdraw amount is greater than balance then raise Insufficient
Funds Exception and if the deposit amount is less than 0 then raise InValidAmountException.*/
import java.util.*;
class InValidAmountException extends Exception
{
    InValidAmountException(String msg)
    {
        super(msg);
    }
}
class InsufficientException extends Exception
{
    InsufficientException(String msg)
    {
        super(msg);
    }
}
class Bank{
    double balance=0.0;
    synchronized void deposit(int amount) throws InValidAmountException
    {
        if(amount<=0)
        {
            throw new InValidAmountException("InValidAmountException............");
        }
        else{
            balance=balance+amount;
            System.out.println(balance);
        }
    }
    synchronized void withdraw(int amount) throws InsufficientException
    {
        if(amount > balance)
        {
            throw new InsufficientException("InsufficientException........");
        }
        else{
            balance=balance-amount;
        }
    }
}
class Dthread extends Thread{
    Bank b;
    int amount;
    Dthread(Bank b,int amount)
    {
        this.b=b;
        this.amount=amount;
    }
    public void run()
    {
        try{
            b.deposit(amount);
        }
        catch(InValidAmountException e)
        {
            System.out.println(e);
        }
    }
}
class Wthread extends Thread{
    Bank b;
    int amount;
    Wthread(Bank b,int amount)
    {
        this.b=b;
        this.amount=amount;
    }
    public void run()
    {
        try{
            b.withdraw(amount);
        }
        catch(InsufficientException e)
        {
            System.out.println(e);
        }
    }
}
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        Bank b=new Bank();
        Dthread d1=new Dthread(b,1000);
        Wthread w1=new Wthread(b,2000);
        d1.start();
        w1.start();
    }
}