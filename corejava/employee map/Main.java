/*1. Create a java application where we have one class like Employee having private fields
like empid, empname and empsal initialize these fields using constructor and provide respective 
setter and getter methods. Take a seperate class like Test, under the main method create details
for 5 employees, now take a map object having keys as employee ids and values as respective
employee objects. We have a static method like viewEmployeeData accepts parameter as integer
which represents the id and also map object as parameter. Inside this method if an employee
is found in the map corresponding to the id we entered print the details of that employee, 
if not found raise an exception*/
import java.util.*;
class EmployeeNotFoundException extends Exception
{
    EmployeeNotFoundException(String message)
    {
       super(message); 
    }
}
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
}
public class Test
{
    static void viewEmployeeData(String emp_id,LinkedHashMap<String,Employee> map)throws EmployeeNotFoundException
    {
        if(map.containsKey(emp_id))
        {
            Employee e=map.get(emp_id);
            System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary());
        }
        else
        {
           EmployeeNotFoundException obj=new EmployeeNotFoundException("No Data Found");
           throw obj;
        }
    }
	public static void main(String[] args)throws EmployeeNotFoundException {
		Employee e1=new Employee("cv101","charan",10000);
		Employee e2=new Employee("cv102","sai",14000);
		Employee e3=new Employee("cv123","hi",23000);
		Employee e4=new Employee("cv134","hello",98000);
		Employee e5=new Employee("cv145","bye",30000);
		LinkedHashMap<String,Employee> hm=new LinkedHashMap<>();
		hm.put(e1.getId(),e1);
		hm.put(e2.getId(),e2);
		hm.put(e3.getId(),e3);
		hm.put(e4.getId(),e4);
		hm.put(e5.getId(),e5);
		viewEmployeeData("cv112",hm);
	}
}






