import java.util.*;
class Employee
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
    
}
class SalaryComparator implements Comparator<Employee>
{
    public int compare(Employee x,Employee y)
    {
        if(x.getSalary()==y.getSalary())
            return 0;
        if(x.getSalary()>y.getSalary())
            return 1;
        return -1;
    }
}
class NameComparator implements Comparator<Employee>
{
    public int compare(Employee x,Employee y)
    {
        return x.getName().compareTo(y.getName());
    }
}
public class Main
{
	public static void main(String[] args) {
		ArrayList<Employee> al=new ArrayList<>();
		
		al.add(new Employee("cv101","hi",10000));
		al.add(new Employee("cv121","hi",40000));
		al.add(new Employee("cv321","hi",78000));
		al.add(new Employee("cv433","hi",95000));
		al.add(new Employee("cv564","hi",50000));
		
		Collections.sort(al,new NameComparator());
		
		for(Employee x:al)
		{
		    System.out.println(x);
		}
	}
}







