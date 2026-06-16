/*1. Create a java application where we have one class like Employee having private fields
like empid, empname and empsal initialize these fields using constructor and provide respective 
setter and getter methods. Take a seperate class like Test, under the main method create details
for 5 employees, now take a map object having keys as employee ids and values as respective
employee objects. We have a static method like viewEmployeeData accepts parameter as integer
which represents the id and also map object as parameter. Inside this method if an employee
is found in the map corresponding to the id we entered print the details of that employee, 
if not found raise an exception*/
import java.util.*;
class Employeenotfound extends Exception
{
    Employeenotfound(String msg)
    {
        super(msg);
    }
}
class Employee{
    private int empid;
    private String empname;
    private double empsal;
    Employee(int empid,String empname,double empsal)
    {
        this.empid=empid;
        this.empname=empname;
        this.empsal=empsal;
    }
    void setid(int empid)
    {
        this.empid=empid;
    }
    int getid()
    {
        return empid;
    }
    String getname()
    {
        return empname;
    }
    double getsal()
    {
        return empsal;
    }
}
class Main{
    static void viewEmployeeData(int empid,LinkedHashMap<Integer,Employee> map) 
    {
        
        try
        {
        if(map.containsKey(empid))
        {
            Employee e=map.get(empid);
            System.out.print(e.getid()+" "+e.getname()+" "+e.getsal());
        }
        else{
            throw new Employeenotfound("not found");
        }
        }
        catch(Employeenotfound e)
        {
            System.out.print(e);
        }
    }
    public static void main(String args[])
    {
        Employee e1=new Employee(1,"sravanthi",56789.90);
        Employee e2=new Employee(2,"sravan",996789.90);
        Employee e3=new Employee(4,"rajesh",976789.90);
        Employee e4=new Employee(5,"sivani",86789.90);
        Employee e5=new Employee(6,"ram",16789.90);
        LinkedHashMap<Integer,Employee> hm= new LinkedHashMap<>();
        hm.put(e1.getid(),e1);
        hm.put(e2.getid(),e2);
        hm.put(e3.getid(),e3);
        hm.put(e4.getid(),e4);
        hm.put(e5.getid(),e5);
        viewEmployeeData(1,hm);
        viewEmployeeData(10,hm);
    }
}