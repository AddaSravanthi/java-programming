/*7. Create a Java Application where we have one class Student, it contains private
fields like student ID, student Name, and student Marks without initialization.
Initialize these private fields by using both setter Injection and Constructor
injection. Add the data of 5 students and then create an ArrayList object by using
the Student class as its Generic type. Add the data of all students to this
ArrayList and then display all of them.
Note: Create the ArrayList Object in a separate user defined class*/
import java.util.*;
class Student
{
    private String std_id;
    private String std_name;
    private int std_marks;
    Student(String std_id,String std_name,int std_marks)
    {
        this.std_id=std_id;
        this.std_name=std_name;
        this.std_marks=std_marks;
    }
    String getId()
    {
        return std_id;
    }
    String getName()
    {
        return std_name;
    }
    int getMarks()
    {
        return std_marks;
    }
    public String toString()
    {
        return std_id+" "+std_name+" "+std_marks;
    }
}
class Main
{
    public static void main(String[] args)
    {
        ArrayList<Student> al=new ArrayList<>();
        Student s1=new Student("cv10","hi",20);
        al.add(s1);
        al.add(new Student("cv11","hello",100));
        al.add(new Student("cv15","bye",400));
        for(Student x:al)
            System.out.println(x+" ");
            Collections.sort(al);
            System.out.println();
            for(Student x:al)
            System.out.println(x+" ");
            
    }
}