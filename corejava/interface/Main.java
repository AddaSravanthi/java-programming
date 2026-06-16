/*Create a jave application where we have one interface it contains two abstract methods
and one defined method having respective parameters and return types.
Inside this interface we have two interfaces having 1 abstract method each.
Take a separate class tike Test and provide implementations for all the templates 
using 3 different ways and invoke all the properties under main method of Test class.*/

import java.util.Scanner;

interface MainInterface
{
    int add(int a,int b);
    double mul(double x,double y);

    default void show(String name)
    {
        System.out.println("Hello "+name);
    }

    interface Inner1
    {
        int square(int n);
    }

    interface Inner2
    {
        String msg(String s);
    }
}

class Main
{
    
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter two integers:");
        int a=sc.nextInt();
        int b=sc.nextInt();

        System.out.println("Enter two doubles:");
        double x=sc.nextDouble();
        double y=sc.nextDouble();

        sc.nextLine();
        System.out.println("Enter name:");
        String name=sc.nextLine();

        MainInterface obj=new MainInterface()
        {
            public int add(int a,int b)
            {
                return a+b;
            }
            public double mul(double x,double y)
            {
                return x*y;
            }
        };

        System.out.println("Addition="+obj.add(a,b));
        System.out.println("Multiplication="+obj.mul(x,y));
        obj.show(name);

        MainInterface.Inner1 i1=new MainInterface.Inner1()
        {
            public int square(int n)
            {
                return n*n;
            }
        };

        System.out.println("Square="+i1.square(a));

        MainInterface.Inner2 i2=(s)->"Message: "+s;

        System.out.println(i2.msg("Welcome"));
    }
}

