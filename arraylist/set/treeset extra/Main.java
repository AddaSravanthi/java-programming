import java.util.*;

class Student {
    private int id;
    private String name;
    private String branch;
    private double marks;

    // Constructor
    Student(int id, String name, String branch, double marks) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.marks = marks;
    }

    // Getters
    int getId() { return id; }
    String getName() { return name; }
    String getBranch() { return branch; }
    double getMarks() { return marks; }

    // Display
    public String toString() {
        return id + " " + name + " " + branch + " " + marks;
    }
}

// Comparator by ID (Descending)
class IdComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s2.getId() - s1.getId(); // descending
    }
}

// Comparator by Name (Descending)
class NameComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s2.getName().compareTo(s1.getName());
    }
}

// Comparator by Marks (Descending)
class MarksComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return Double.compare(s2.getMarks(), s1.getMarks());
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose sorting: 1-ID 2-Name 3-Marks");
        int choice = sc.nextInt();

        TreeSet<Student> set;

        // Select comparator based on user choice
        if (choice == 1) {
            set = new TreeSet<>(new IdComparator());
        } else if (choice == 2) {
            set = new TreeSet<>(new NameComparator());
        } else {
            set = new TreeSet<>(new MarksComparator());
        }

        // Adding 5 students
        set.add(new Student(101, "Asha", "CSE", 85));
        set.add(new Student(105, "Ravi", "ECE", 90));
        set.add(new Student(103, "Kiran", "IT", 78));
        set.add(new Student(102, "Meena", "CSE", 92));
        set.add(new Student(104, "Arjun", "EEE", 88));

        // Display
        System.out.println("\nSorted Student Details:");
        for (Student s : set) {
            System.out.println(s);
        }
    }
}