/*Create a Java Application where we have one class it contains one ArrayList having few student
details and we have one static method having ArrayList as parameter and returns LinkedList
in this method add students from ArrayList to LinkedList who got above 35 marks and Print 
in descending order based on marks.*/
import java.util.*;
class Student
{
    private String stuid;
    private String name;
    private double marks;
    Student(String stuid,String name,double marks)
    {
        this.stuid=stuid;
        this.name=name;
        this.marks=marks;
    }
    String getid()
    {
        return stuid;
    }
    String getname()
    {
        return name;
    }
    double getmarks()
    {
        return marks;
    }
    public String toString()
    {
        return stuid+" "+name+" "+marks;
    }
}
class Markscom implements Comparator<Student>
{
    public int compare(Student a,Student b)
    {
        if(a.getmarks()<b.getmarks())
        {
            return 1;
        }
        else if(a.getmarks()>b.getmarks())
        {
            return -1;
        }
        else{
            return a.getname().compareTo(b.getname());
        }
        
    }
}
class Main{
    static LinkedList<Student> getPassstudents(ArrayList<Student> al)
    {
        LinkedList<Student> li=new LinkedList<>();
        for(Student s:al)
        {
            if(s.getmarks()>35)
            {
                li.add(s);
            }
        }
        Collections.sort(li,new Markscom());
        return li;
        
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        ArrayList<Student> al=new ArrayList<>();
        for(int i=1;i<=3;i++)
        {
            al.add(new Student(s.next(),s.next(),s.nextDouble()));
        }
        LinkedList<Student> li=getPassstudents(al);
        for(Student m:li)
        {
            System.out.println(m);
        }
    }
}