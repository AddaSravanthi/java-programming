/*Create a Java Application where we have a Bank account and perform following operations:

a. Create a BankAccount class with a private balance variable

b. Creatgone thread that deposits money into the account

c. Create another thread that withdraws money from the account

d. Ensure that the balance never becomes negative

e. Use synchronization and inter-thread communication where required.

f. Display the final balance after all operations

g. Provide dynamic input for deposit and withdrawal amounts*/
import java.util.*;
class BankAccount{
    private double balance=10000.89;
    synchronized void deposit(int amount)
    {
        balance=balance+amount;
        System.out.println("deposit:"+amount);
        System.out.println("tot:"+balance);
        notify();
    }
    synchronized void withdraw(int amount)
    {
        if(amount > balance)
        {
            try{
                wait();
            }
            catch(Exception e)
            {
                
            }
        }
        else{
            balance=balance-amount;
            System.out.println("withdraw "+amount);
            System.out.println("total"+balance);
        }
    }
    double getbal()
    {
        return balance;
    }
}
class Dthread extends Thread{
    BankAccount b;
    int amount;
    Dthread(BankAccount b,int amount)
    {
        this.b=b;
        this.amount=amount;
    }
    public void run()
    {
        b.deposit(amount);
    }
}
class Wthread extends Thread{
    BankAccount b;
    int amount;
    Wthread(BankAccount b,int amount)
    {
        this.b=b;
        this.amount=amount;
    }
    public void run()
    {
        b.withdraw(amount);
    }
}
class Main{
    public static void main(String args[]) throws InterruptedException
    {
        Scanner s=new Scanner(System.in);
        BankAccount b=new BankAccount();
        Dthread d=new Dthread(b,s.nextInt());
        Wthread w=new Wthread(b,s.nextInt());
        d.start();
        d.join();
        w.start();
        System.out.println(b.getbal());
    }
}