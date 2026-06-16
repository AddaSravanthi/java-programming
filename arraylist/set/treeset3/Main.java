/*3. Create a Java Application where we need to create an object of TreeSet and add
multiple employee salaries to the object then display the values of Highest and
Lowest salaries, then display the range of salaries, Then salaries which are less
than the given value and the salaries which are greater than the given value.*/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		
		TreeSet<Double> salaries = new TreeSet<>();
		
		salaries.add(25000.0);
		salaries.add(50000.0);
		salaries.add(35000.0);
		salaries.add(45000.0);
		salaries.add(30000.0);
		
		System.out.println("All Salaries: " + salaries);
		
		System.out.println("Lowest Salary: " + salaries.first());
		System.out.println("Highest Salary: " + salaries.last());
		
		System.out.println("Salary Range: " + salaries.first() + " to " + salaries.last());
		
		System.out.println("Salaries less than 40000: " + salaries.headSet(40000.0));
		System.out.println("Salaries greater than 40000: " + salaries.tailSet(40000.0));
	}
}