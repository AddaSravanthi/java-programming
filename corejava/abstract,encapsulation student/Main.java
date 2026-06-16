/*Create a Java Application with an abstract class named Student. Take private fields like 
'studentName', 'studentPhone Number', 'studentAge', 'studentMarks' Then initialize these 
variables while creating the object. Provide setter and getter methods for all fields.
Validations before initialization like Mobile Number must be 10 digits and must start 
with 6, 7, 8, or 9. Age must be between 18 and 21 and marks must be between 0 and 100.

Conditions:

Take at least 3 student details.

Create a class College with a static method display with Student object as parameter.
In this method, is student marks are above 35 then print student details Like studentName, 
studentAge, studentMobileNumbers and studentMarks else print a user-friendly massage "Failed"
and print studentName
Invoke display method under main method of class Test to see details of all Three students.*/
import java.util.*;
abstract class Student
{
    private String name;
    private long number;
    private int age;
    private int marks;
    Student(String name,long number,int age,int marks)
    {
        if(number<6000000000L || number>9999999999L)
        {
            System.out.print("invalid number");
        }
        if(age<18 || age>21)
        {
            System.out.print("invalid age");
            
        }
        if(marks<0 || marks>100)
        {
            System.out.print("invalid marks");
        }
        this.name=name;
        this.number=number;
        this.age=age;
        this.marks=marks;
    }
    String getname()
    {
        return name;
    }
    long getnum()
    {
        return number;
    }
    int getage()
    {
        return age;
    }
    int getmarks()
    {
        return marks;
    }
    public void setStudentPhoneNumber(long phone) {
        if (number>=6000000000L && number<=9999999999L)  {
            this.number = phone;
        } else {
            System.out.println("Invalid Phone Number");
        }
    }

    public void setStudentAge(int age) {
        if (age >= 18 && age <= 21) {
            this.age= age;
        } else {
            System.out.println("Invalid Age");
        }
    }

    public void setStudentMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid Marks");
        }
    }
}
class Cc extends Student
{
    Cc(String name,long number,int age,int marks)
    {
        super(name,number,age,marks);
    }
}
class College
{
    static void display(Student s)
    {
        if(s.getmarks()>35)
        {
            System.out.println(s.getname());
            System.out.println(s.getmarks());
            System.out.println(s.getnum());
            System.out.println(s.getage());
            System.out.println("pass....");
        }
        else{
            System.out.println("fail");
        }
    }
}
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        College.display(new Cc("sravanthi",6305509225L,21,98));
        Student s2=new Cc(s.next(),s.nextLong(),s.nextInt(),s.nextInt());
        College.display(s2);
        
    }
}