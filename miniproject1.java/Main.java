import java.util.*;

// ================= STUDENT =================
class Student {
    String name, username, password, phone, studentId;

    Student(String name, String username, String password, String phone) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.phone = phone;
        this.studentId = "CN" + (1000 + new Random().nextInt(9000));
    }
}

// ================= COURSE =================
class Course {
    String name, duration;
    double fee, rating;
    int placement;

    Course(String n, String d, double f, double r, int p) {
        name = n;
        duration = d;
        fee = f;
        rating = r;
        placement = p;
    }

    void display() {
        System.out.println("\n📘 Course: " + name);
        System.out.println("⏳ Duration : " + duration);
        System.out.println("💰 Fee      : ₹" + fee);
        System.out.println("⭐ Rating    : " + rating);
        System.out.println("📈 Placement: " + placement + "%");
    }
}

// ================= INSTITUTE =================
class Institute {
    String name;
    List<Course> courses = new ArrayList<>();

    Institute(String name) {
        this.name = name;
    }
}

// ================= MAIN =================
public class Main {
    

    static Scanner sc = new Scanner(System.in);
    static List<Student> students = new ArrayList<>();
    static Map<String, Map<String, List<Institute>>> data = new HashMap<>();
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String BRIGHT_RED = "\u001B[91m";
public static final String BRIGHT_GREEN = "\u001B[92m";
public static final String BRIGHT_YELLOW = "\u001B[93m";
public static final String BRIGHT_BLUE = "\u001B[94m";
public static final String BRIGHT_PURPLE = "\u001B[95m";
public static final String BRIGHT_CYAN = "\u001B[96m";
public static final String ORANGE = "\u001B[38;5;208m";
public static final String PINK = "\u001B[38;5;205m";
public static final String GOLD = "\u001B[38;5;220m";

    public static String bold="\u001B[1m";
    static void printCourseNestBanner() {

    System.out.println(BRIGHT_RED + "\n=============================== WELCOME TO ==============================" + RESET);

    System.out.println(CYAN +bold+
    "   _____   ____  _    _ _____   _____ ______ _   _ ______  _____ _______");
    System.out.println(
    "  / ____| / __ \\| |  | |  __ \\ / ____|  ____| \\ | |  ____|/ ____|__   __|");
    System.out.println(
    " | |     | |  | | |  | | |__) | (___ | |__  |  \\| | |__  | (___    | |   ");
    System.out.println(
    " | |     | |  | | |  | |  _  / \\___ \\|  __| | . ` |  __|  \\___ \\   | |   ");
    System.out.println(
    " | |____ | |__| | |__| | | \\ \\ ____) | |____| |\\  | |____ ____) |  | |   ");
    System.out.println(
    "  \\_____| \\____/ \\____/|_|  \\_\\_____/|______|_| \\_|______|_____/   |_|   "
    + RESET);

    System.out.println(GOLD + "\n                                 COURSENEST – Where Learning Begins 📚" + RESET);
}
    public static void main(String[] args) {
        printCourseNestBanner();
        loadData();

        while (true) {
            System.out.println(PINK+"\n================= 🎓 COURSENEST ================="+RESET);
            System.out.println(BRIGHT_PURPLE+"1. Signup");
            System.out.println("2. Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit"+RESET);
            System.out.print(BRIGHT_GREEN+"👉 Enter your choice: "+RESET);

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1: signup(); break;
                case 2: login(); break;
                case 3: adminLogin(); break;
                case 4: System.out.println(BLUE+"👋 Thank you!"+RESET); return;
                default: System.out.println(BRIGHT_RED+"❌ Invalid choice!. Try again"+RESET);
            }
        }
    }

    // ================= LOAD DATA =================
    static void loadData() {

        data.put("Hyderabad", new HashMap<>());
        data.get("Hyderabad").put("Ameerpet", createInstitutes("Hyderabad","Ameerpet"));
        data.get("Hyderabad").put("Madhapur", createInstitutes("Hyderabad","Madhapur"));
        data.get("Hyderabad").put("Kukatpally", createInstitutes("Hyderabad","Kukatpally"));
        data.get("Hyderabad").put("Gachibowli", createInstitutes("Hyderabad","Gachibowli"));

        data.put("Bangalore", new HashMap<>());
        data.get("Bangalore").put("BTM Layout", createInstitutes("Bangalore","BTM Layout"));
        data.get("Bangalore").put("Marathahalli", createInstitutes("Bangalore","Marathahalli"));
        data.get("Bangalore").put("Electronic City", createInstitutes("Bangalore","Electronic City"));
        data.get("Bangalore").put("Whitefield", createInstitutes("Bangalore","Whitefield"));

        data.put("Chennai", new HashMap<>());
        data.get("Chennai").put("T Nagar", createInstitutes("Chennai","T Nagar"));
        data.get("Chennai").put("Velachery", createInstitutes("Chennai","Velachery"));
        data.get("Chennai").put("OMR", createInstitutes("Chennai","OMR"));
        data.get("Chennai").put("Anna Nagar", createInstitutes("Chennai","Anna Nagar"));
    }

    // ================= CREATE INSTITUTES =================
    static List<Institute> createInstitutes(String city, String area) {

        List<Institute> list = new ArrayList<>();

        if (city.equalsIgnoreCase("Hyderabad")) {

            String[] names = {
                    BRIGHT_BLUE+"NareshIT " + area,
                    "DurgaSoft " + area,
                    "Jspiders " + area,
                    "Ace Academy " + area+RESET
            };

            for (String n : names) {
                Institute i = new Institute(n);
                i.courses.add(new Course(BRIGHT_CYAN+"Java Full Stack", "6 Months", 45000, 4.6, 92));
                i.courses.add(new Course("Python Full Stack", "4 Months", 30000, 4.5, 88));
                i.courses.add(new Course("Software Testing", "3 Months", 25000, 4.4, 85));
                list.add(i);
            }
        }

        else if (city.equalsIgnoreCase("Bangalore")) {

            String[] names = {
                    BRIGHT_BLUE+"Besant Technologies " + area,
                    "QSpiders " + area,
                    "Pentagon Space " + area,
                    "ExcelR " + area+RESET
            };

            for (String n : names) {
                Institute i = new Institute(n);
                i.courses.add(new Course(BRIGHT_CYAN+"Python Full Stack", "6 Months", 42000, 4.5, 90));
                i.courses.add(new Course("Data Analytics", "5 Months", 50000, 4.7, 93));
                i.courses.add(new Course("DevOps Engineering", "4 Months", 48000, 4.6, 91));
                list.add(i);
            }
        }

        else {

            String[] names = {
                    BRIGHT_BLUE+"Greens Technology " + area,
                    "FITA Academy " + area,
                    "ACTE Institute " + area,
                    "Softlogic Systems " + area+RESET
            };

            for (String n : names) {
                Institute i = new Institute(n);
                i.courses.add(new Course(BRIGHT_CYAN+"UI/UX Design", "4 Months", 35000, 4.4, 80));
                i.courses.add(new Course("Machine Learning", "6 Months", 60000, 4.8, 95));
                i.courses.add(new Course("Cloud Computing", "5 Months", 55000, 4.7, 92));
                list.add(i);
            }
        }

        return list;
    }

    // ================= SIGNUP =================
    static void signup() {

        System.out.println(PINK+"\n============= 📝 Student Registration ============="+RESET);

        System.out.print(BRIGHT_GREEN+"Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        String password;
        while (true) {
            System.out.print("Enter Password (Min 6 chars, 1 Upper, 1 lower, 1 number, 1 special): "+RESET);
            password = sc.nextLine();

            if (!validatePassword(password))
                System.out.println(BRIGHT_RED+"❌ Weak Password! Try again...."+RESET);
            else break;
        }

        String phone;
        while (true) {
            System.out.print(BRIGHT_GREEN+"Enter Phone (10 digits starting 6-9): "+RESET);
            phone = sc.nextLine();

            if (!validatePhone(phone))
                System.out.println(BRIGHT_RED+"❌ Invalid Phone Number! Try again."+RESET );
            else break;
        }

        students.add(new Student(name, username, password, phone));
        System.out.println(BRIGHT_GREEN+"✅ Signup Successful!"+RESET);
    }

    // ================= LOGIN =================
    static void login() {

        System.out.print(BRIGHT_GREEN+"Enter Username: ");
        String u = sc.nextLine();

        System.out.print("Enter Password: ");
        String p = sc.nextLine();

        for (Student s : students) {
            if (s.username.equals(u) && s.password.equals(p)) {
                System.out.println("✅ Login Successful!"+RESET);
                explore(s);
                return;
            }
        }

        System.out.println(BRIGHT_RED+"❌ Invalid Credentials!"+RESET);
    }

    // ================= STUDENT FLOW =================
    static void explore(Student s) {

        List<String> cities = new ArrayList<>(data.keySet());

        System.out.println(BRIGHT_GREEN+"\n🌍 Select City:"+RESET);
        for (int i = 0; i < cities.size(); i++)
            System.out.println((i + 1) + ". " + cities.get(i));
            System.out.print(BRIGHT_GREEN+"👉 Enter your choice: ");

        String city = cities.get(sc.nextInt() - 1);

        List<String> areas = new ArrayList<>(data.get(city).keySet());

        System.out.println("\n📍 Select Area:");
        for (int i = 0; i < areas.size(); i++)
            System.out.println((i + 1) + ". " + areas.get(i));

        String area = areas.get(sc.nextInt() - 1);

        List<Institute> insts = data.get(city).get(area);

        System.out.println("\n🏫 Select Institute:");
        for (int i = 0; i < insts.size(); i++)
            System.out.println((i + 1) + ". " + insts.get(i).name);

        Institute inst = insts.get(sc.nextInt() - 1);

        System.out.println("\n📚 Select Course:"+RESET);
        for (int i = 0; i < inst.courses.size(); i++)
            System.out.println((i + 1) + ". " + inst.courses.get(i).name);

        Course c = inst.courses.get(sc.nextInt() - 1);

        c.display();
        payment(s, inst, c);
    }

    // ================= PAYMENT =================
    static void payment(Student s, Institute inst, Course c) {

        System.out.println(BRIGHT_BLUE+"\n💳 Payment Options:"+RESET);
        System.out.println(BRIGHT_PURPLE+"1. Full Payment");
        System.out.println("2. EMI"+RESET);
        int ch = sc.nextInt();
        System.out.println(BRIGHT_GREEN+"Enter your choice:"+RESET);
        if (ch == 1) {
            System.out.println(BRIGHT_PURPLE+"💰 Total Amount: ₹" + c.fee+RESET);
        } else {
            System.out.println(BRIGHT_GREEN+"\n📆 Choose EMI Plan:"+RESET);
            System.out.println(BRIGHT_PURPLE+"1. 3 Months");
            System.out.println("2. 6 Months"+RESET);
            int emi = sc.nextInt();

            if (emi == 1)
                System.out.println(BRIGHT_BLUE+"Monthly EMI: ₹" + (c.fee / 3));
            else if(emi ==2)
                System.out.println("Monthly EMI: ₹" + (c.fee / 6)+RESET);
            else
                System.out.println(BRIGHT_RED+"Invalid option....."+RESET);
        }

        System.out.println(BRIGHT_GREEN+"\n🎉 Enrollment Successful....!"+RESET);
        System.out.println(BRIGHT_CYAN+"👤 Name: " + s.name);
        System.out.println("🆔 ID: " + s.studentId);
        System.out.println("🏫 Institute: " + inst.name);
        System.out.println("📘 Course: " + c.name+RESET);
    }

    // ================= ADMIN =================
    static void adminLogin() {

        System.out.print("Admin Username: ");
        String u = sc.nextLine();

        System.out.print("Admin Password: ");
        String p = sc.nextLine();

        if (u.equals("admin") && p.equals("admin123")) {
            adminMenu();
        } else {
            System.out.println("❌ Invalid Admin Login!");
        }
    }

    static void adminMenu() {
        while (true) {
            System.out.println("\n===== 🛠 ADMIN PANEL =====");
            System.out.println("1. View Students");
            System.out.println("2. Add Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View Courses");
            System.out.println("5. Add Course");
            System.out.println("6. Delete Course");
            System.out.println("7. Exit");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1: viewStudents(); break;
                case 2: signup(); break;
                case 3: deleteStudent(); break;
                case 4: viewCourses(); break;
                case 5: addCourse(); break;
                case 6: deleteCourse(); break;
                default: return;
            }
        }
    }

    static void viewStudents() {
        System.out.println("\n👥 Students List:");
        for (Student s : students) {
            System.out.println(s.studentId + " | " + s.username + " | " + s.phone);
        }
    }

    static void deleteStudent() {
        System.out.print("Enter username to delete: ");
        String u = sc.nextLine();
        students.removeIf(s -> s.username.equals(u));
        System.out.println("✅ Student Deleted!");
    }

    static void viewCourses() {
        for (String city : data.keySet()) {
            for (String area : data.get(city).keySet()) {
                for (Institute i : data.get(city).get(area)) {
                    System.out.println("\n🏫 " + i.name);
                    for (Course c : i.courses)
                        System.out.println(" - " + c.name);
                }
            }
        }
    }

    static void addCourse() {

        List<String> cities = new ArrayList<>(data.keySet());
        System.out.println("Select City:");
        for (int i = 0; i < cities.size(); i++)
            System.out.println((i + 1) + ". " + cities.get(i));

        String city = cities.get(sc.nextInt() - 1);

        List<String> areas = new ArrayList<>(data.get(city).keySet());
        System.out.println("Select Area:");
        for (int i = 0; i < areas.size(); i++)
            System.out.println((i + 1) + ". " + areas.get(i));

        String area = areas.get(sc.nextInt() - 1);

        List<Institute> insts = data.get(city).get(area);
        System.out.println("Select Institute:");
        for (int i = 0; i < insts.size(); i++)
            System.out.println((i + 1) + ". " + insts.get(i).name);

        Institute inst = insts.get(sc.nextInt() - 1);
        sc.nextLine();

        System.out.print("Course Name: ");
        String name = sc.nextLine();

        System.out.print("Duration: ");
        String dur = sc.nextLine();

        System.out.print("Fee: ");
        double fee = sc.nextDouble();

        System.out.print("Rating: ");
        double rating = sc.nextDouble();

        System.out.print("Placement %: ");
        int place = sc.nextInt();

        inst.courses.add(new Course(name, dur, fee, rating, place));
        System.out.println("✅ Course Added!");
    }

    static void deleteCourse() {
        System.out.print("Enter course name to delete: ");
        String name = sc.nextLine();

        for (String city : data.keySet()) {
            for (String area : data.get(city).keySet()) {
                for (Institute i : data.get(city).get(area)) {
                    i.courses.removeIf(c -> c.name.equalsIgnoreCase(name));
                }
            }
        }
        System.out.println("✅ Course Deleted!");
    }

    // ================= VALIDATION =================
    static boolean validatePhone(String phone) {
        return phone.matches("^[6-9][0-9]{9}$");
    }

    static boolean validatePassword(String pass) {
        return pass.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=]).{6,}$");
    }
}