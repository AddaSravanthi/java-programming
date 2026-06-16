/*Create a java application where we have one abstract class like Student contains fields
like Std_id, Std_name, Std_marks without initialization then initialize these variables
while creating object, inherit this class into Student Details class where we have
3 non-static methods like enterld, enterName, enterMarks which contains local fields 
like Std_id, Std_name, Std_marks one each then initialize Student class fields by passing
these local variable values, and we have a method like display which displays the Student 
details, enter the data of 5 students and display the data of specific student based on user
requirement by providing dynamic inputs.*/
import java.util.*;

abstract class Student {
    int std_id;
    String std_name;
    int std_marks;

    // Constructor (initialization while creating object)
    Student(int id, String name, int marks) {
        this.std_id = id;
        this.std_name = name;
        this.std_marks = marks;
    }
}

class StudentDetails extends Student {

    StudentDetails(int id, String name, int marks) {
        super(id, name, marks);
    }

    // Methods with local variables
    void enterId(int id) {
        int std_id = id;           // local variable
        this.std_id = std_id;      // assign to instance variable
    }

    void enterName(String name) {
        String std_name = name;
        this.std_name = std_name;
    }

    void enterMarks(int marks) {
        int std_marks = marks;
        this.std_marks = std_marks;
    }

    void display() {
        System.out.println("ID: " + std_id);
        System.out.println("Name: " + std_name);
        System.out.println("Marks: " + std_marks);
    }
}

class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        ArrayList<StudentDetails> list = new ArrayList<>();

        // Input 5 students
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Name:");
            String name = sc.nextLine();

            System.out.println("Enter Marks:");
            int marks = sc.nextInt();

            // Constructor initialization
            StudentDetails s = new StudentDetails(id, name, marks);

            // Also using methods (as per question)
            s.enterId(id);
            s.enterName(name);
            s.enterMarks(marks);

            list.add(s);
        }

        // Search
        System.out.println("Enter ID to search:");
        int searchId = sc.nextInt();

        boolean found = false;

        for (StudentDetails s : list) {
            if (s.std_id == searchId) {
                System.out.println("Student Found:");
                s.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }
    }
}