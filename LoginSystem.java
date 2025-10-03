import java.io.Console;

public class LoginSystem {
    public static void main(String[] args) {
        String correctUsername = "makinde";
        String correctPassword = "mj@46";
        Console console = System.console(); 
        
        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < 3 && !loggedIn) {
            String username = console.readLine("Enter Username: ");
            
            char[] passwordArray = console.readPassword("Enter Password: ");
            String password = new String(passwordArray);
            
            if (username.equals(correctUsername) && password.equals(correctPassword)) {
                System.out.println(" Login Successful! Welcome " + username);
                loggedIn = true;
            } else {
                attempts++;
                System.out.println(" Incorrect Username or Password. Attempts left: " + (3 - attempts));
            }
        }

        if (!loggedIn) {
            System.out.println("Max attempts reached. Login failed.");
        }
    }
}