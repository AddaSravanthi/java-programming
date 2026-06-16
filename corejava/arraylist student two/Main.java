/*Create a java application where we have a class like Student having private fields 
like std id, std name, std_marks without initialization provide setter and getters for 
these variables and the take a separate class Test, create a ArrayList object and add 6 
student details to this then display the student data in descending order based on marks 
if they got same marks then sort according to name in dictionary order.*/
import java.util.*;
class Student {
    private int std_id;
    private String std_name;
    private double std_marks;
    public int getStdId() {
        return std_id;
    }

    public String getStdName() {
        return std_name;
    }

    public double getStdMarks() {
        return std_marks;
    }
    public void setStdId(int std_id) {
        this.std_id = std_id;
    }

    public void setStdName(String std_name) {
        this.std_name = std_name;
    }

    public void setStdMarks(double std_marks) {
        this.std_marks = std_marks;
    }
    public String toString()
    {
        return std_id+" "+std_name+" "+std_marks;
    }
}
class Markscom implements Comparator<Student>
{
    public int compare(Student a,Student b)
    {
        if(a.getStdMarks()>b.getStdMarks())
        {
            return 1;
        }
        else if(a.getStdMarks()<b.getStdMarks())
        {
            return -1;
        }
        else{
           return a.getStdName().compareTo(b.getStdName());
        }
    }
}
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        ArrayList<Student> al=new ArrayList<>();
        int n=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            Student m=new Student();
            m.setStdId(s.nextInt());
            m.setStdName(s.next());
            m.setStdMarks(s.nextDouble());
            al.add(m);
        }
        Collections.sort(al,new Markscom());
        for(Student c:al)
        {
            System.out.println(c);
        }
    }
}