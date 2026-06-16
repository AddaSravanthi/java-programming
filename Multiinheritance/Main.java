interface Printable
{
    void print();
}
interface Showable
{
    void show();
}
class Multiinheritance implements Printable,Showable
{
     void print()
    {
        System.out.println("this is printable statement ");
    }
}
void show()
{
    System.out.println("this is showable statement ");
    
}
public static void main(String args[])
{
    Multiinheritance obj=new Multiinheritance();
       obj.print();
       obj.show();
}
}