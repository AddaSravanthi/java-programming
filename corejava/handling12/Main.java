/*Create a Java application where a Student class has private fields id, name,
and score. Create n student objects by providing dynamic input. While accepting 
input, if the score is not in the range 1 to 100, throw a user-defined exception 
named InvalidScoreException. If the score is less than 35, throw another
user-defined exception named Student FailedException. If the score is greater
than or equal to 35, display the result as Passed. Handle all exceptions and display
meaningful messages. The program execution should not terminate abruptly.*/
import java.util.*;
class InvalidScoreException extends Exception
{
    InvalidScoreException(String msg)
    {
        super(msg);
    }
}
class FailedException extends Exception
{
    FailedException(String msg)
    {
        super(msg);
    }
}
class Student
{
    private int id;
    private String name;
    private int score;
    Student(int id,String name,int score) throws InvalidScoreException,FailedException
    {
        this.id=id;
        this.name=name;
        if(score<1 || score>100)
        {
            throw new InvalidScoreException(".............."); 
        }
        if(score <35)
        {
            throw new FailedException(",,,,,,,,,,,,,,,,,,");
        }
        this.score=score;
    }
    void display()
    {
        System.out.print(id+" "+name+" "+score);
    }
}
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            try{
            Student st=new Student(s.nextInt(),s.next(),s.nextInt());
            st.display();
            }
            catch(InvalidScoreException e)
            {
                System.out.print(e);
            }
            catch(FailedException e)
            {
                System.out.print(e);
            }
        }
        
    }
}