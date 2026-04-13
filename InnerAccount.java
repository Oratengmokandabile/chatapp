2
import java.util.Scanner;

class Account { 
    // Instance variables to store registered user data
    private String registeredUsername = "";
    private String registeredPassword = "";
    private String registeredCellphone = "";
    private Scanner inputuser = new Scanner(System.in);

    // Check username format (contains underscore, max 5 chars, alphanumeric with underscore)
    boolean checkusername(String username) {
        if(username.contains("_") && username.length() <= 5 && username.matches("[a-zA-Z0-9_]+")) {
            System.out.println("Username successfully captured");
            return true;
        } else {
            System.out.println("Username is not correctly formatted. Please ensure your username contains an underscore and is no more than five characters in length.");
            return false;
        }
    }

    // Check password format (min 8 chars, at least 1 capital, 1 digit, 1 special char)
    boolean checkpassword(String password) {
        boolean hasCapital = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        // Check each character
        for(int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if(Character.isUpperCase(c)) {
                hasCapital = true;
            }
            if(Character.isDigit(c)) {
                hasDigit = true;
            }
            if(!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }
        
        if(password.length() >= 8 && hasCapital && hasDigit && hasSpecial) {
            System.out.println("Password successfully captured.");
            return true;
        } else {
            System.out.println("Password is not correctly formatted; please ensure password contains at least eight characters, a capital letter, a number, and a special character");
            return false;
        }
    }
    
    // Check cellphone number format
    boolean checkcellphone(String cellphoneNumber) {
        if(cellphoneNumber.startsWith("+27") && cellphoneNumber.length() == 12) {
            // Check if remaining characters are digits
            String remaining = cellphoneNumber.substring(3);
            if(remaining.matches("\\d+")) {
                System.out.println("Cell phone number successfully added");
                return true;
            }
        }
        System.out.println("Cell phone number incorrectly formatted or does not contain international code");
        return false;
    }
    
    void registeruser() {
        System.out.println("\n=====REGISTER=====");
        System.out.print("Enter username: ");
        String username = inputuser.nextLine();
        System.out.print("Enter your password: ");
        String password = inputuser.nextLine();
        System.out.print("Enter your South African cellphone number: ");
        String cellphoneNumber = inputuser.nextLine();

        // Check if all conditions are true
        if(checkusername(username) && checkpassword(password) && checkcellphone(cellphoneNumber)) {
            registeredUsername = username;
            registeredPassword = password;
            registeredCellphone = cellphoneNumber;
            System.out.println("Registration successful!");
            System.out.println("\nYou can now login with your credentials.");
        } else {
            System.out.println("Registration failed. Please try again.");
        }
    }

    void loginuser() {
        if(registeredUsername.isEmpty()) {
            System.out.println("\nNo user registered. Please register first.");
            return;
        }
        
        int attempts = 3;
        boolean success = false;

        System.out.println("\n=====LOGIN=====");

        while(attempts > 0 && !success) {
            System.out.print("Enter username: ");
            String username = inputuser.nextLine();
            System.out.print("Enter your password: ");
            String password = inputuser.nextLine();
            System.out.print("Enter your South African cell-phone number: ");
            String cellphoneNumber = inputuser.nextLine();
            
            if(username.equals(registeredUsername) && password.equals(registeredPassword) && cellphoneNumber.equals(registeredCellphone)) {
                System.out.println("\n✓ Login successful! Welcome " + username + " ✓");
                success = true;
            } else {
                attempts--;
                if(attempts > 0) {
                    System.out.println("\n✗ Login failed. You have " + attempts + " attempts remaining.");
                } else {
                    System.out.println("\n✗ Login failed. No more attempts remaining.");
                }
            }
        }
    }

    public static void main(String[] args) {
        Account account = new Account();
        Scanner menuScanner = new Scanner(System.in);
        int choice;
        
        System.out.println("===================================");
        System.out.println("     WELCOME TO ACCOUNT SYSTEM     ");
        System.out.println("===================================");
        
        do {
            System.out.println("\n======= MENU =======");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1-3): ");
            
            choice = menuScanner.nextInt();
            menuScanner.nextLine(); // Consume newline
            
            switch(choice) {
                case 1:
                    account.registeruser();
                    break;
                case 2:
                    account.loginuser();
                    break;
                case 3:
                    System.out.println("\nExiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        } while(choice != 3);
        
        menuScanner.close();
    }
}



        
                
            

            


            
             

            

        


        


