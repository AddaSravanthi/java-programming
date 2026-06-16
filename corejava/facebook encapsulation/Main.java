/*Create a java application where we have one class like Facebook, it contains 2 private fields
like email and password, initialize these variables using a constructor and provide respective
setter and getter methods. Take a separate class like User and create an account for Facebook 
under main method of User class. Now print the details of account. Now ask the user if he want 
to change the password or not. Perform the operation respectively.*/
import java.util.*;
class Facebook {
    private String email;
    private String password;
    Facebook(String email, String password) {
        this.email = email;
        this.password = password;
    }
String getEmail() {
        return email;
    }

    String getPassword() {
        return password;
    }

    void setPassword(String password) {
        this.password = password;
    }
}
 class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Facebook fb = new Facebook("Sravs@gmail.com", "Sravs@12345");
        System.out.print("Do you want to change password?");
        int choice = sc.nextInt();
        if (choice==1) {
            System.out.print("Enter new password: ");
            String newPass = sc.next();
            fb.setPassword(newPass);
            System.out.println("password updated successfully!");
            System.out.println("New Password: " + fb.getPassword());
        } else {
            System.out.println("password not changed.");
        }
    }
}