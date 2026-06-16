/*1. Create a java application where we have one class like Instagram having 3 private fields
like username, phone number and password. Initialize these variables using a constructor by 
providing necessary validations (phone number must have 10 digits, and password must contain at
least 8 characters). We have one more class like User having two methods like
Login (String username, String password) and changePassword(String newPassword) 
having respective logics. Now under the main method first create an account for
Instagram then call the login method if the login method returns true print 
"Login Successful" else raise and handle a custom defined exception like 
"InvalidCredentials Exception" and then ask user for password change.*/
import java.util.*;
class InvalidCredentialsException extends Exception {
    InvalidCredentialsException(String msg) {
        super(msg);
    }
}
class Instagram {
    private String username;
    private long phone;
    private String password;
    Instagram(String username, long phone, String password) {
        if (phone<=6000000000L || phone>=9999999999L) {
            System.out.println("Phone number must be 10 digits");
            return;
        }
        if (password.length() < 8) {
            System.out.println("Password must be at least 8 characters");
            return;
        }

        this.username = username;
        this.phone = phone;
        this.password = password;
    }
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

class User {
    private Instagram insta;
    User(Instagram insta) {
        this.insta = insta;
    }
    boolean login(String username, String password) {
        if(insta.getUsername().equals(username) &&
               insta.getPassword().equals(password))
               {
             return true;
               }
               else{
                   return false;
               }
    }
    public void changePassword(String newPassword) {
        if (newPassword.length() >= 8) {
            insta.setPassword(newPassword);
            System.out.println("Password changed successfully!");
        } else {
            System.out.println("Password must be at least 8 characters");
        }
    }
}
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Instagram insta = new Instagram("sravanthi", 9876543210L, "password123");

        User user = new User(insta);

        try {
            System.out.print("Enter username: ");
            String uname = sc.next();

            System.out.print("Enter password: ");
            String pass = sc.next();

            if (user.login(uname, pass)) {
                System.out.println("Login Successful");
            } else {
                throw new InvalidCredentialsException("Invalid Credentials");
            }

        } catch (InvalidCredentialsException e) {
            System.out.println(e);
        }
        System.out.print("Do you want to change password? (yes/no): ");
        String choice = sc.next();

        if (choice.equalsIgnoreCase("yes")) {
            System.out.print("Enter new password: ");
            String newPass = sc.next();
            user.changePassword(newPass);
        } else {
            System.out.println(" No changes made.");
        }
    }
}