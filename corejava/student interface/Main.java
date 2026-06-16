/*Create a java application where we have one abstract class like Student contains fields
like Std_id, Std_name, Std_marks without initialization then initialize these variables
while creating object, inherit this class into Student Details class where we have 
3 non-static methods like enterld, enterName, enterMarks which contains local fields 
like Std_id, Std_name, Std_marks one each then initialize Student class fields by passing 
these local variable values, and we have a method like display which displays the Student
details, enter the data of 5 students and display the data of specific student based on 
user requirement by providing dynamic inputs.*/
import java.util.*;

// ✅ Abstract class
abstract class Student {
    protected int std_id;
    protected String std_name;
    protected double std_marks;

    // Constructor to initialize values
    Student(int std_id, String std_name, double std_marks) {
        this.std_id = std_id;
        this.std_name = std_name;
        this.std_marks = std_marks;
    }

    // Abstract method
    abstract void display();
}

// ✅ Child class
class StudentDetails extends Student {

    // Constructor
    StudentDetails(int id, String name, double marks) {
        super(id, name, marks);
    }

    // Method to enter ID
    public static int enterId(Scanner sc) {
        System.out.print("Enter Student ID: ");
        int std_id = sc.nextInt();
        return std_id;
    }

    // Method to enter Name
    public static String enterName(Scanner sc) {
        System.out.print("Enter Student Name: ");
        String std_name = sc.next();
        return std_name;
    }

    // Method to enter Marks
    public static double enterMarks(Scanner sc) {
        System.out.print("Enter Student Marks: ");
        double std_marks = sc.nextDouble();
        return std_marks;
    }

    // Display method
    void display() {
        System.out.println("ID: " + std_id);
        System.out.println("Name: " + std_name);
        System.out.println("Marks: " + std_marks);
    }
}

// ✅ Main class
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array to store 5 students
        StudentDetails[] students = new StudentDetails[5];

        // Taking input for 5 students
        for (int i = 0; i < 5; i++) {
            System.out.println("\nEnter details for Student " + (i + 1));

            int id = StudentDetails.enterId(sc);
            String name = StudentDetails.enterName(sc);
            double marks = StudentDetails.enterMarks(sc);

            students[i] = new StudentDetails(id, name, marks);
        }

        // Asking user which student to display
        System.out.print("\nEnter Student ID to display details: ");
        int searchId = sc.nextInt();

        boolean found = false;

        // Searching student
        for (int i = 0; i < 5; i++) {
            if (students[i].std_id == searchId) {
                System.out.println("\n✅ Student Found:");
                students[i].display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ Student not found");
        }
    }
}