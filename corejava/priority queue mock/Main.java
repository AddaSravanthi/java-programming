/*Create a Java Application where we have one class Student, which contains three private fields namely stdld, stdName, stdMarks. Implement Constructor Injection and Setter Injection for all fields. We also have another class Test where we need to create a PriorityQueue Object, add 5 Student details to the PriorityQueue and print the Object of Queue which should print the data in descending order of marks. While printing, the student data should be displayed along with the Rank for each student.

Note:

Do not use import keyword.

following order is for reference or an example output.

stdld-stdName - stdMarks - Rank

5-Alex-30-1

3-John-25-2

9-Robin-22-3

2-Frank-12-4

7-kelvin-10-5*/
import java.util.*;
class Student
{
    private int std_id;
    private String std_name;
    private int std_marks;
    Student(int std_id,String std_name,int std_marks)
    {
        this.std_id=std_id;
        this.std_name=std_name;
        this.std_marks=std_marks;
    }
    int getId()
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
        return ""+std_id+" "+std_name+" "+std_marks;
    }
    
}
class MarksComparator implements Comparator<Student>
{
    public int compare(Student x,Student y)
    {
        if(x.getMarks()==y.getMarks()){
            return -(x.getId()-y.getId());
        }
        if(x.getMarks()<y.getMarks())
            return 1;
        return  -1;
    }
}
public class Main
{
	public static void main(String[] args) {
	   PriorityQueue<Student> al=new PriorityQueue<>(new MarksComparator());
	    al.add(new Student(1,"hi",55));
	    al.add(new Student(3,"bye",100));
	    al.add(new Student(56,"cls",100));
	    al.add(new Student(13,"hello",45));
	  
	    
	   int rank=1;
	   while(!al.isEmpty())
	   {
	       System.out.println(al.poll()+" "+rank);
	       rank++;
	   }
	}
}





