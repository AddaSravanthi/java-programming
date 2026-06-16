import java.util.*;
class Employee implements Comparable<Employee>
{
    private String emp_id;
    private String emp_name;
    private double emp_salary;
    Employee(String emp_id,String emp_name,double emp_salary)
    {
        this.emp_id=emp_id;
        this.emp_name=emp_name;
        this.emp_salary=emp_salary;
    }
    String getId()
    {
        return emp_id;
    }
    String getName()
    {
        return emp_name;
    }
    double getSalary()
    {
        return emp_salary;
    }
    public String toString()
    {
        return emp_id+" "+emp_name+" "+String.format("%.2f",emp_salary);
    }
    public int compareTo(Employee x)
    {
    //     if(emp_salary==x.emp_salary)
    //     return 0;
    //     if(emp_salary<x.emp_salary)
    //         return 1;
    //     return -1;
        return (int)(emp_salary-x.emp_salary);
    }
    // public int compareTo(Employee x)
    // {
    //   return -emp_name.compareTo(x.emp_name);
    // }
    
}
public class Main
{
	public static void main(String[] args) {
		ArrayList<Employee> al=new ArrayList<>();
		
		al.add(new Employee("cv101","hi",10000));
		al.add(new Employee("cv121","hello",40000));
		al.add(new Employee("cv321","ci",78000));
		al.add(new Employee("cv433","hi",95000));
		al.add(new Employee("cv564","bye",50000));
		
		Collections.sort(al);
		for(Employee x:al)
		{
		    System.out.println(x);
		}
	}
}







