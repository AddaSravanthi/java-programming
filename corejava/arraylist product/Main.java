/*1. Create a Java application where we have to create any List object then 
we have to add n no of product details like product id, product name and product 
price to list object then display all products details in both ascending order and
descending order Based on Product price.*/
import java.util.*;
class Product{
    private int id;
    private String name;
    private double price;
    Product(int id,String name,double price)
    {
        this.id=id;
        this.name=name;
        this.price=price;
    }
    int getid()
    {
        return id;
    }
    String getname()
    {
        return name;
    }
    double getprice()
    {
        return price;
    }
    public String toString()
    {
        return id+" "+name+" "+String.format("%.2f",price);
    }
}
class PriceAsc implements Comparator<Product>
{
    public int compare(Product a,Product b)
    {
        if(a.getprice()>b.getprice())
        {
            return 1;
        }
        else if(a.getprice()<b.getprice())
        {
            return -1;
        }
        else{
            return 0;
        }
    }
}
class Pricedesc implements Comparator<Product>
{
    public int compare(Product a,Product b)
    {
        if(a.getprice()<b.getprice())
        {
            return 1;
        }
        else if(a.getprice()>b.getprice())
        {
            return -1;
        }
        else{
            return 0;
        }
    }
}
class Main{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        ArrayList<Product> al=new ArrayList<>();
        int n=s.nextInt();
        for(int i=0;i<n;i++)
        {
            al.add(new Product(s.nextInt(),s.next(),s.nextDouble()));
        }
        Collections.sort(al,new PriceAsc());
        for(Product p:al)
        {
            System.out.print(p+" ");
        }
        System.out.println();
         Collections.sort(al,new Pricedesc());
        for(Product p:al)
        {
            System.out.print(p+" ");
        }
    }
}