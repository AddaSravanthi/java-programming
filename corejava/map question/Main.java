/*Create a Java application where we have to create a user defined class like employee,
it contains variables like empid, empname and empsalary with parameterized constructor, 
setter and getter methods then we have to create object of any map then we have to 
add n no. Of emp details and manager ID values into map object then display all employees
details in descending order based on emp salary.*/
import java.util.*;
class Employee{
    private int id;
    private String name;
    private int salary;
    Employee(int id,String name,int salary)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    void setid(int id)
    {
        this.id=id;
    }
    void setname(String name)
    {
        this.name=name;
    }
    void setsal(int salary)
    {
        this.salary=salary;
    }
    int getid()
    {
        return id;
    }
    String getname()
    {
        return name;
    }
    int getsal()
    {
        return salary;
    }
    public String toString()
    {
        return id+" "+name+" "+salary;
    }
}
class Salarycom implements Comparator<Employee>
{
    public int compare(Employee a,Employee b)
    {
        if(a.getsal()>b.getsal())
        {
            return 1;
        }
        else if(a.getsal()<b.getsal()){
            return -1;
        }
        else
        {
            return a.getname().compareTo(b.getname());
        }
    }
}
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        Map<Integer,Employee> m=new HashMap<>();
        int n=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            m.put(s.nextInt(),new Employee(s.nextInt(),s.next(),s.nextInt()));
        }
        ArrayList<Employee> al=new ArrayList<>(m.values());
        Collections.sort(al,new Salarycom());
        for(Employee e:al)
        {
            System.out.println(e);
        }
        
    }
}
