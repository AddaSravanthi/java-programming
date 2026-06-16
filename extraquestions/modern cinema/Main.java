//modern cinema
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        boolean m=sc.nextBoolean();
        boolean d=sc.nextBoolean();
        int r=10;
        if(age<13 || age>=65){
            r=7;
        }
        if(m){
            r-=2;
        }
        if(d){
            r+=3;
        }
        if((age<7 && d) || age>=120 || age<=0){
            System.out.println("Access Denied");
        }
        else{
            System.out.println("Rs. "+r);
        }
    }
}
