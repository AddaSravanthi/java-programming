/*Create a Java application with a class that contains a default constructor and 
a parameterized constructor, two static methods and two non-static methods, each 
with appropriate parameters and return types. In the main() method, create a single
object of the class to invoke the constructors and the non-static methods, and call 
the static methods using the class name by providing dynamic user inputs. Print the
return value of each method call*/
import java.util.*;

class Demo {

    // Default constructor
    Demo() {
        System.out.println("Default Constructor Called");
    }

    // Parameterized constructor
    Demo(int x) {
        System.out.println("Parameterized Constructor: " + x);
    }

    // Static methods
    static int add(int a, int b) {
        return a + b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }

    // Non-static methods
    int sub(int a, int b) {
        return a - b;
    }

    int div(int a, int b) {
        return a / b;
    }
}

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Object creation
        Demo d = new Demo();
        Demo d2 = new Demo(10);

        // Inputs
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        // Static methods
        System.out.println("Addition: " + Demo.add(a, b));
        System.out.println("Multiplication: " + Demo.multiply(a, b));

        // Non-static methods
        System.out.println("Subtraction: " + d.sub(a, b));
        System.out.println("Division: " + d.div(a, b));
    }
}