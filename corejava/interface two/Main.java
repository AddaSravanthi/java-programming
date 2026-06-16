/*Create a Java application with two interfaces 11 and 12, each declaring an abstract method 
with the same name and return type. Provide the implementation of this method in a concrete
child class that implements both interfaces. The method should be invoked using interface
reference variables (i.e.. using 11 and 12 reference types) rather than the child class reference.*/
interface I1 {
    void show();
}

interface I2 {
    void show();
}

// Child class
class Demo implements I1, I2 {
    public void show() {
        System.out.println("Method implemented from both interfaces");
    }
}

class Main {
    public static void main(String[] args) {

        I1 obj1 = new Demo();
        I2 obj2 = new Demo();

        obj1.show(); // using I1 reference
        obj2.show(); // using I2 reference
    }
}