/*Create a Java application that simulates a Payment Processing System. Declare an abstract 
class Payments with an abstract method pay(). Create three concrete subclasses namely Upi.
NetBanking and Card, each extending the Payments class and providing their own implementation 
of the pay() method. In the Main class, define a static method make Payment() that accepts a 
Payments reference as a parameter and invokes the pay() method on it. In the main() method, 
create objects of all three subclasses and prompt the user to enter a choice, where entering 
1 should invoke the pay() method of Upi, entering 2 should invoke the pay() method of NetBanking 
and entering 3 should invoke the pay() method of Card. Use a switch case to handle the user's 
choice and pass the appropriate object to make Payment(), thus achieving Runtime Polymorphism. 
If the user enters any other value, display an appropriate error message.*/
import java.util.*;

abstract class Payments {
    abstract void pay();
}

class Upi extends Payments {
    void pay() {
        System.out.println("Payment done using UPI");
    }
}

class NetBanking extends Payments {
    void pay() {
        System.out.println("Payment done using NetBanking");
    }
}

class Card extends Payments {
    void pay() {
        System.out.println("Payment done using Card");
    }
}

class Main {

    static void makePayment(Payments p) {
        p.pay();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. UPI\n2. NetBanking\n3. Card");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        Payments p;
        switch (choice) {
            case 1:
                p = new Upi();
                makePayment(p);
                break;
            case 2:
                p = new NetBanking();
                makePayment(p);
                break;
            case 3:
                p = new Card();
                makePayment(p);
                break;
            default:
                System.out.println("❌ Invalid choice");
        }
    }
}