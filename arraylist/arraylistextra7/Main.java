import java.util.*;
class   Employee
{
    private String emp_id;
    private String emp_name;
    private float emp_sal;
    Employee(String emp_id,String emp_name,float emp_sal)
    {
        this.emp_id=emp_id;
        this.emp_name=emp_name;
        this.emp_sal=emp_sal;
    }
    String getId()
    {
        return emp_id;
    }
    String getName()
    {
        return emp_name;
    }
    float getSal()
    {
        return emp_sal;
    }
    public String toString()
    {
        return emp_id+" "+emp_name+" "+emp_sal;
    }
}
class Main
{
    public static void main(String[] args)
    {
        ArrayList<Employee> al=new ArrayList<>();
        Employee e1=new Employee("cv10","hi",20000);
        Employee e2=new Employee("cv11","hello",10000);
        Employee e3=new Employee("cv15","bye",40000);
        Employee e4=new Employee("cv12","hyd",80000);
        Employee e5=new Employee("cv06","hnk",60000);
        al.add(e1);
        al.add(e2);
        al.add(e3);
        al.add(e4);
        al.add(e5);
        for(int i=0;i<al.size();i++)
        {
            for(int j=i+1;j<al.size();j++)
            {
                if(al.get(i).getSal()>al.get(j).getSal())
                {
                    Employee t=al.get(i);
                    al.set(i,al.get(j));
                    al.set(j,t);
                }
            }
        }
        float sum=0,c=0;
        for(int i=0;i<al.size();i++)
        {
            sum=sum+(al.get(i).getSal());
            c++;
        }
        float avg=(float)sum/c;
        for(int i=0;i<al.size();i++)
        {
            if(al.get(i).getSal()>avg)
            {
                System.out.println(al.get(i));
            }
        }
    }
}
/*import java.util.ArrayList;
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
public class Main
{
	public static void main(String[] args) {
		ArrayList<Employee> al=new ArrayList<>();
		
		al.add(new Employee("cv101","hi",10000));
		al.add(new Employee("cv121","hi",40000));
		al.add(new Employee("cv321","hi",78000));
		al.add(new Employee("cv433","hi",95000));
		al.add(new Employee("cv564","hi",50000));
		
		double avg=0;
		for(Employee x: al)
		{
		    avg=avg+x.getSalary();
		}
		avg=avg/al.size();
		for(Employee x:al)
		{
		    if(x.getSalary()>avg)
		        System.out.println(x);
		}
	}
}

*/
/*import java.util.ArrayList;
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
public class Main
{
	public static void main(String[] args) {
		ArrayList<Employee> al=new ArrayList<>();
		
		al.add(new Employee("cv101","hi",10000));
		al.add(new Employee("cv121","hi",40000));
		al.add(new Employee("cv321","hi",78000));
		al.add(new Employee("cv433","hi",95000));
		al.add(new Employee("cv564","hi",50000));
		
		for(int i=0;i<al.size();i++)
		{
		    for(int j=i+1;j<al.size();j++)
		    {
		        if(al.get(i).getSalary()>al.get(j).getSalary())
		        {
		            Employee t=al.get(i);
		            al.set(i,al.get(j));
		            al.set(j,t);
		        }
		    }
		}
		
		for(Employee x:al)
		{
		    System.out.println(x);
		}
	}
}







*/