import java.util.*;

class Student {
    String name;
    String username;
    String password;
    String studentId;

    Student(String name, String username, String password) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.studentId = generateStudentId();
    }

    private String generateStudentId() {
        Random r = new Random();
        return "CN" + (1000 + r.nextInt(9000));
    }
}

class Course {
    String name;
    String duration;
    double fee;
    double rating;
    int placementPercentage;

    Course(String name, String duration, double fee, double rating, int placementPercentage) {
        this.name = name;
        this.duration = duration;
        this.fee = fee;
        this.rating = rating;
        this.placementPercentage = placementPercentage;
    }

    void displayCourse() {
        System.out.println("Course Name      : " + name);
        System.out.println("Duration         : " + duration);
        System.out.println("Fee              : ₹" + fee);
        System.out.println("Rating           : ⭐ " + rating);
        System.out.println("Placements       : " + placementPercentage + "%");
        System.out.println("--------------------------------------------");
    }
}

class Institute {
    String name;
    List<Course> courses = new ArrayList<>();

    Institute(String name) {
        this.name = name;
    }

    void addCourse(Course c) {
        courses.add(c);
    }

    void displayCourses() {
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i).name);
        }
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static List<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("        COURSENEST – Where Learning Begins");
        System.out.println("==============================================");

        while (true) {
            System.out.println("\n1. Signup");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1)
                signup();
            else if (choice == 2)
                login();
            else
                break;
        }
    }

    static void signup() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Create Username: ");
        String username = sc.nextLine();

        System.out.print("Create Password: ");
        String password = sc.nextLine();

        Student s = new Student(name, username, password);
        students.add(s);

        System.out.println("Signup Successful!");
        System.out.println("Your Student ID: " + s.studentId);
    }

    static void login() {
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        for (Student s : students) {
            if (s.username.equals(username) && s.password.equals(password)) {
                System.out.println("Login Successful!");
                showCities(s);
                return;
            }
        }
        System.out.println("Invalid Credentials!");
    }

    static void showCities(Student student) {

        System.out.println("\nSelect City:");
        System.out.println("1. Hyderabad");
        System.out.println("2. Bangalore");
        System.out.println("3. Chennai");
        int city = sc.nextInt();

        if (city == 1)
            showAreas(student, "Hyderabad");
        else if (city == 2)
            showAreas(student, "Bangalore");
        else
            showAreas(student, "Chennai");
    }

    static void showAreas(Student student, String city) {

        List<String> areas = new ArrayList<>();

        if (city.equals("Hyderabad")) {
            areas = Arrays.asList("Ameerpet", "Madhapur", "Kukatpally");
        } else if (city.equals("Bangalore")) {
            areas = Arrays.asList("BTM Layout", "Marathahalli", "Electronic City");
        } else {
            areas = Arrays.asList("T Nagar", "Velachery", "OMR");
        }

        System.out.println("\nAvailable Areas in " + city + ":");
        for (int i = 0; i < areas.size(); i++)
            System.out.println((i + 1) + ". " + areas.get(i));

        int choice = sc.nextInt();
        sc.nextLine();

        showInstitutes(student, areas.get(choice - 1));
    }

    static void showInstitutes(Student student, String area) {

        List<String> institutes = new ArrayList<>();

        // HYDERABAD AREAS
        if (area.equals("Ameerpet")) {
            institutes = Arrays.asList(
                    "TechZone Ameerpet",
                    "CodeMaster Ameerpet",
                    "Prime IT Ameerpet",
                    "Future Skills Ameerpet");
        }

        else if (area.equals("Madhapur")) {
            institutes = Arrays.asList(
                    "NextGen Madhapur",
                    "SkillHub Madhapur",
                    "Innovatech Madhapur");
        }

        else if (area.equals("Kukatpally")) {
            institutes = Arrays.asList(
                    "SkillForge Kukatpally",
                    "TechBridge Kukatpally",
                    "IT World Kukatpally");
        }

        // BANGALORE AREAS
        else if (area.equals("BTM Layout")) {
            institutes = Arrays.asList(
                    "SkillHub BTM",
                    "CodeCraft BTM",
                    "Silicon Academy BTM");
        }

        else if (area.equals("Marathahalli")) {
            institutes = Arrays.asList(
                    "Innovatech Marathahalli",
                    "Prime IT Marathahalli",
                    "FutureTech Marathahalli");
        }

        else if (area.equals("Electronic City")) {
            institutes = Arrays.asList(
                    "TechZone EC",
                    "NextGen EC",
                    "SkillForge EC");
        }

        // CHENNAI AREAS
        else if (area.equals("T Nagar")) {
            institutes = Arrays.asList(
                    "FutureTech T Nagar",
                    "CodeMaster T Nagar",
                    "TechBridge T Nagar");
        }

        else if (area.equals("Velachery")) {
            institutes = Arrays.asList(
                    "Marina Tech Velachery",
                    "IT Hub Velachery",
                    "Prime Skills Velachery");
        }

        else if (area.equals("OMR")) {
            institutes = Arrays.asList(
                    "TechBridge OMR",
                    "NextGen OMR",
                    "SkillForge OMR");
        }

        System.out.println("\nInstitutes in " + area + ":");
        for (int i = 0; i < institutes.size(); i++)
            System.out.println((i + 1) + ". " + institutes.get(i));

        int choice = sc.nextInt();
        sc.nextLine();

        showInstitute(student, institutes.get(choice - 1));
    }

    static void showInstitute(Student student, String instituteName) {

        Institute inst = new Institute(instituteName);

        // Different courses per institute
        inst.addCourse(new Course("Java Full Stack", "6 Months", 45000, 4.6, 92));
        inst.addCourse(new Course("Python Full Stack", "6 Months", 40000, 4.5, 90));
        inst.addCourse(new Course("Data Science", "8 Months", 60000, 4.8, 95));
        inst.addCourse(new Course("Cyber Security", "6 Months", 55000, 4.7, 93));

        System.out.println("\nInstitute: " + inst.name);
        System.out.println("Available Courses:");
        inst.displayCourses();

        int choice = sc.nextInt();

        Course selected = inst.courses.get(choice - 1);

        System.out.println("\nCourse Details:");
        selected.displayCourse();

        processPayment(student, selected, inst.name);
    }

    static void processPayment(Student student, Course course, String instituteName) {

        System.out.println("\n1. Full Payment");
        System.out.println("2. EMI");
        int paymentChoice = sc.nextInt();

        if (paymentChoice == 1)
            System.out.println("Total Amount: ₹" + course.fee);
        else
            System.out.println("Monthly EMI (3 Months): ₹" + (course.fee / 3));

        System.out.println("\n======================================");
        System.out.println("Enrollment Successful!");
        System.out.println("Student Name : " + student.name);
        System.out.println("Student ID   : " + student.studentId);
        System.out.println("Institute    : " + instituteName);
        System.out.println("Course       : " + course.name);
        System.out.println("======================================");
    }
}
