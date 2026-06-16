/*1. Create a Java application where we have one interface like Movie having fields 
like M. NAME = "RRR" and PRICE 250 Also create a separate abstract 
class 'Theatre having private fields Mneme and price. These values should not be initialized 
directly but we have to initialize by using constructor injection. The abstract class contain
an abstract method display(). Inherit this abstract class in a concrete class like BookMyShow,
where the user provides values while creating the object. Compare the provided values with the 
values defined in the interface. If the values match, print "Ticket Booked Successfully" and 
display the movie name and price using the display() method; otherwise, raise a user-defined 
exception Invalid Details Exception.*/
import java.util.Scanner;
interface Movie {
    String M_NAME = "RRR";
    int PRICE = 250;
}

class InvalidDetailsException extends Exception {
    InvalidDetailsException(String msg) {
        super(msg);
    }
}

abstract class Theatre {

    private String mName;
    private int price;

    Theatre(String mName, int price) {
        this.mName = mName;
        this.price = price;
    }

    public String getMName() {
        return mName;
    }

    public int getPrice() {
        return price;
    }

    abstract void display();
}

class BookMyShow extends Theatre implements Movie {

    BookMyShow(String mName, int price) {
        super(mName, price);
    }


    void display() {
        try {
            if (getMName().equals(M_NAME) && getPrice() == PRICE) {
                System.out.println("Ticket Booked Successfully");
                System.out.println("Movie Name: " + getMName());
                System.out.println("Price: " + getPrice());
            } else {
                throw new InvalidDetailsException("Invalid Movie Details");
            }
        } catch (InvalidDetailsException e) {
            System.out.println(e.getMessage());
        }
    }
}


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Movie Name:");
        String name = sc.nextLine();

        System.out.println("Enter Price:");
        int price = sc.nextInt();

        BookMyShow b = new BookMyShow(name, price);
        b.display();
    }
}