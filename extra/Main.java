/*Create a java application where we have one interface having 2 undefined methods 
having P&RT respectively. Inherit this interface into an abstract class having one 
parameterized constructor. Inherit this abstract class into 3 concrete class and provide 
overriding for abstract methods. Now under the main method of separate class like Test 
create 3 custom defined threads with respect to Runnable interface using lambda expression.
3 threads must invoke the overridden methods from 3 concrete classes respectively.
And 3 threads must execute one after the other.*/
import java.util.*;
interface one
{
    int m1(int a);
    int m2(float a);
}
abstract class A implements one
{
    A(int a)
    {
        System.out.println(a);
    }
}

