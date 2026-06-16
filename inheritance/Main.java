
import java.util.*;
import java.lang.*;
class Person
{
		int aadhar;
		String surname;
		String name;
		String dob;
		int age;
		Scanner s=new Scanner(System.in);
		void readData()
		{
				System.out.print("Enter Aadhar number=");
				aadhar=s.nextInt();
				System.out.print("Enter Surname=");
				surname=s.next();
				System.out.print("Enter Name=");
				name=s.next();
				System.out.print("Enter DOB(dd/mm/yyyy)=");
				dob=s.next();
				System.out.print("Enter age=");
				age=s.nextInt();
		}
		
		void displayData()
		{
				System.out.println("Aadhar number= "+aadhar);
				
				System.out.println("Surname= "+surname);
				
				System.out.println("Name= "+name);
				
				System.out.println("DOB= "+dob);
				
				System.out.println("Age= "+age);
				
		}
		
}

class Student extends Person
{
		int admnno;
		String clgname;
		String course;
		int yr;
		Scanner s=new Scanner(System.in);
		void readData()
		{        
				System.out.print("Enter Aadhar number=");
				aadhar=s.nextInt();
				System.out.print("Enter Surname=");
				surname=s.next();
				System.out.print("Enter Name=");
				name=s.next();
				System.out.print("Enter DOB(dd/mm/yyyy)=");
				dob=s.next();
				System.out.print("Enter age=");
				age=s.nextInt();
				System.out.print("Enter College Name=");
				clgname=s.next();
				System.out.print("Enter Admn Number=");
				admnno=s.nextInt();
				System.out.print("Enter Course=");
				course=s.next();
				System.out.print("Enter year=");
				yr=s.nextInt();
				
		}
		
		void displayData()
		{		
			System.out.println("\nStudent Information\n");
				System.out.println("Aadhar number= "+aadhar);
				
				System.out.println("Surname= "+surname);
				
				System.out.println("Name= "+name);
				
				System.out.println("DOB= "+dob);
				
				System.out.println("Age= "+age);
				System.out.println("Admn Number="+admnno);
				
				System.out.println("College Name="+clgname);
				
				System.out.println("Course="+course);
				
				System.out.println("year="+yr);
					
				
		}
}


public class Inheritance
{
	public static void main(String args[])
	{
			
			Student s=new Student();
			s.readData();
			s.displayData();
	}
}


