import java.util.*;
class Student implements Comparable<Student>
{
    private int std_id;
    private String std_name;
    private float std_marks;
    Student(int std_id,String std_name,float std_marks)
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
    float getMarks()
    {
        return std_marks;
    }
    public String toString()
    {
        return std_id+" "+std_name+" "+std_marks;
    }
    public int compareTo(Student i)
    {
        int r=this.std_id%10;
        int x=i.std_id%10;
        if(r > x)
        {
            return 1;
        }
        else{
            return -1;
        }
    
    }
}
class Main
{
    public static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        ArrayList<Student> al=new ArrayList<>();
       for(int i=0;i<3;i++)
       {
           al.add(new Student(s.nextInt(),s.next(),s.nextFloat()));
       }
       System.out.println(al);
       Collections.sort(al);
       System.out.println(al);
       
    }
}