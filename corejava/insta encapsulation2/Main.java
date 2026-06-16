/* Create a java application where we have class Insta which contain two private fields
like username, password provide setter and getters for these variables and we have a 
class User which contain methods like login and changeName, in login method ask user 
to enter their password if it matches then direct him to changeName method or else ask
them to reset password and after that operation again redirect them to login. 
In changeName ask user to enter password if it matches then reset the username 
and display new username to user or else reset the password and try again to 
reset username invoke login under main method by providing dynamic inputs.*/
import java.util.*;

// ✅ Insta class
class Insta {
    private String username;
    private String password;

    // Constructor
    Insta(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getters
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // Setters
    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

// ✅ User class
class User {
    Insta insta;
    Scanner sc = new Scanner(System.in);

    // Constructor Injection
    User(Insta insta) {
        this.insta = insta;
    }

    // 🔹 Login method
    public void login() {
        System.out.print("Enter password: ");
        String pass = sc.next();

        if (insta.getPassword().equals(pass)) {
            System.out.println("✅ Login successful");
            changeName(); // go to change name
        } else {
            System.out.println("❌ Wrong password! Reset password.");

            System.out.print("Enter new password: ");
            String newPass = sc.next();
            insta.setPassword(newPass);

            System.out.println("✅ Password reset successful. Please login again.\n");

            login(); // retry login
        }
    }

    // 🔹 Change Username method
    public void changeName() {
        System.out.print("Re-enter password to change username: ");
        String pass = sc.next();

        if (insta.getPassword().equals(pass)) {
            System.out.print("Enter new username: ");
            String newName = sc.next();
            insta.setUsername(newName);

            System.out.println("✅ Username updated successfully!");
            System.out.println("New Username: " + insta.getUsername());
        } else {
            System.out.println("❌ Wrong password! Resetting password...");

            System.out.print("Enter new password: ");
            String newPass = sc.next();
            insta.setPassword(newPass);

            System.out.println("🔁 Try again...\n");
            changeName(); // retry
        }
    }
}

// ✅ Main class
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Dynamic input
        System.out.print("Create username: ");
        String uname = sc.next();

        System.out.print("Create password: ");
        String pass = sc.next();

        Insta insta = new Insta(uname, pass);
        User user = new User(insta);

        // Start login process
        user.login();
    }
}