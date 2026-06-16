interface Printable
{
    public void print();
    
}
interface showable extends Printable
{
    public void show();
}
 class InterInherit implements showable
{
    public void print()
    { System.out.println("sgcsr");
    
}
public void show()
{
    System.out.println("college");
}
public static void main(String args[])
{
    InterInherit in=new InterInherit();
       in.print();
       in.show();
}
}
