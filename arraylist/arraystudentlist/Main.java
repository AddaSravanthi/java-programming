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
        /*if(this.std_id > i.std_id)
        {
            return 1;
        }
        else{
            return -1;
        }*/
        if(this.std_name.compareTo(i.std_name)>0)
        {
            return 1;
        }
        else
        {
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
       for(int i=0;i<5;i++)
       {
           al.add(new Student(s.nextInt(),s.next(),s.nextFloat()));
       }
       System.out.println(al);
       Collections.sort(al);
       System.out.println(al);
       float sum=0,c=0;
       for(int i=0;i<al.size();i++)
       {
          sum=sum+(al.get(i).getMarks());
          c++;
       }
       float avg=sum/c;
       for(int i=0;i<al.size();i++)
       {
           if(al.get(i).getMarks()>avg)
           {
               System.out.println(al.get(i));
           }
       }
    }
}