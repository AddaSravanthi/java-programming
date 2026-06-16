/*Create a java application where we have class Employee having private fields like 
emp id, emp name, emp salary and emp designation provide setter and getter methods 
for these variables and we have a class Main having a method like insert having parameters 
like emp_id, emp_name, emp_salary and emp_designation here add the Employee data to an 
ArrayList(min 5 Employees data), and another method like display which displays the data 
in sorted order based on salary(managers should not be sorted)then initially add the data
and then display them by providing dynamic inputs*/
import java.util.*;
class Employee {
    private int emp_id;
    private String emp_name;
    private double emp_salary;
    private String emp_designation;
    public int getEmpId() 
    { return emp_id; }
    public String getEmpName()
    { return emp_name; }
    public double getEmpSalary() { return emp_salary; }
    public String getEmpDesignation() { return emp_designation; }
    public void setEmpId(int id) { this.emp_id = id; }
    public void setEmpName(String name) { this.emp_name = name; }
    public void setEmpSalary(double salary) { this.emp_salary = salary; }
    public void setEmpDesignation(String desig) { this.emp_designation = desig; }

    public String toString() {
        return emp_id + " " + emp_name + " " +
               String.format("%.2f", emp_salary) + " " + emp_designation;
    }
}
class Salarycom implements Comparator<Employee>
{
    public int compare(Employee a,Employee b)
    {
        if(a.getEmpSalary()>b.getEmpSalary())
        {
            return 1;
        }
        else if(a.getEmpSalary()>b.getEmpSalary())
        {
            return -1;
        }
        else{
            return 0;
        }
    }
}
class Main{
    static ArrayList<Employee> al=new ArrayList<>();
    static void insert(int id,String name,double sal,String desg)
    {
        Employee e=new Employee();
        e.setEmpId(id);
        e.setEmpName(name);
        e.setEmpSalary(sal);
        e.setEmpDesignation(desg);
        al.add(e);
    }
    static void display()
    {
        ArrayList<Employee> managers=new ArrayList<>();
        ArrayList<Employee> others=new ArrayList<>();
        for(Employee e:al)
        {
            if(e.getEmpDesignation().equalsIgnoreCase("Managers"))
            {
                managers.add(e);
            }
            else{
                others.add(e);
            }
        }
        Collections.sort(others,new Salarycom());
        for(Employee e:others)
        {
            System.out.println(e);
        }
        for(Employee e:managers)
        {
            System.out.println(e);
        }
        
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            insert(s.nextInt(),s.next(),s.nextDouble(),s.next());
        }
        display();
    }
}
