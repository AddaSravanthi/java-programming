/*Create a Java Application where we have to create a class like Product, it contains 
variables like productid, productName and product Price without values then we have to 
generate getter methods and parameterized constructor, then we have to create class like 
CollectionFramework, It contains method like display having parameter as TreeMap object and 
return nothing, we have to provide five product details and product manufacturing company name 
to the TreeMap object then display all products details in descending based on product Price 
with respect to display method and invoke display method under main of class Test by providing 
dynamic inputs*/
import java.util.*;

class Product
{
    private int productId;
    private String productName;
    private double productPrice;

    // Parameterized Constructor
    Product(int productId, String productName, double productPrice)
    {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    // Getter Methods
    public int getProductId()
    {
        return productId;
    }

    public String getProductName()
    {
        return productName;
    }

    public double getProductPrice()
    {
        return productPrice;
    }
}

class CollectionFramework
{
    // display method
    void display(TreeMap<Double, String> tm)
    {
        System.out.println("\nProducts Details In Descending Order Based On Price\n");

        for(Map.Entry<Double, String> e : tm.entrySet())
        {
            System.out.println("Product Price : " + e.getKey());
            System.out.println(e.getValue());
            System.out.println("--------------------------------");
        }
    }
}

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        // Descending order based on product price
        TreeMap<Double, String> tm =
                new TreeMap<>(Collections.reverseOrder());

        // Taking dynamic inputs
        for(int i = 1; i <= 5; i++)
        {
            System.out.println("Enter Product " + i + " Details");

            System.out.print("Enter Product Id : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Product Price : ");
            double price = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Manufacturing Company Name : ");
            String company = sc.nextLine();

            // Creating Product Object
            Product p = new Product(id, name, price);

            // Storing details in TreeMap
            String details =
                    "Product Id : " + p.getProductId() + "\n" +
                    "Product Name : " + p.getProductName() + "\n" +
                    "Company Name : " + company;

            tm.put(p.getProductPrice(), details);

            System.out.println();
        }

        // Calling display method
        CollectionFramework cf = new CollectionFramework();
        cf.display(tm);
    }
}
/*import java.util.*;

class Product
{
    private int productId;
    private String productName;
    private double productPrice;
    private String companyName;

    // Parameterized Constructor
    Product(int productId,
            String productName,
            double productPrice,
            String companyName)
    {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.companyName = companyName;
    }

    // Getter Methods
    public int getProductId()
    {
        return productId;
    }

    public String getProductName()
    {
        return productName;
    }

    public double getProductPrice()
    {
        return productPrice;
    }

    // toString Method
    public String toString()
    {
        return "Product Id : " + productId +
               "\nProduct Name : " + productName +
               "\nProduct Price : " + productPrice +
               "\nCompany Name : " + companyName;
    }
}

class CollectionFramework
{
    void display(TreeMap<Double, Product> tm)
    {
        System.out.println("\nProducts In Descending Order\n");

        for(Map.Entry<Double, Product> e : tm.entrySet())
        {
            System.out.println(e.getValue());

            System.out.println("--------------------------");
        }
    }
}

class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        TreeMap<Double, Product> tm =
            new TreeMap<>(Collections.reverseOrder());

        for(int i=1;i<=5;i++)
        {
            System.out.println("Enter Product "+i+" Details");

            System.out.print("Enter Product Id : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Product Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Product Price : ");
            double price = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Company Name : ");
            String company = sc.nextLine();

            Product p =
                new Product(id,name,price,company);

            tm.put(price,p);

            System.out.println();
        }

        CollectionFramework cf =
            new CollectionFramework();

        cf.display(tm);
    }
}*/