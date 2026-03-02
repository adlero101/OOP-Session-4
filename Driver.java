package Banking;
import java.util.Scanner;

public class Driver {
    private static Scanner sc = new Scanner(System.in);
    private static Bank bank = new Bank("Adler Bank");

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- WELCOME TO " + bank.getBankName().toUpperCase() + " ---");
            System.out.println("1. Bank Admin\n2. Customer\n3. Exit");
            System.out.print("Select Role: ");
            
            if (!sc.hasNextInt()) { sc.nextLine(); continue; }
            int role = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (role) {
                case 1 -> adminMenu();
                case 2 -> customerMenu();
                case 3 -> running = false;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void adminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Customer\n2. Search\n3. Delete\n4. Display All\n5. Create Account (MANDATORY FOR LOGIN)\n6. Back");
            int choice = sc.nextInt(); sc.nextLine(); 

            switch (choice) {
                case 1 -> {
                    System.out.print("First Name: "); String f = sc.nextLine();
                    System.out.print("Last Name: "); String l = sc.nextLine();
                    bank.addCustomer(f, l);
                    System.out.println("Customer Added.");
                    System.out.println(">>> NOTE: Use Option 5 to create an account for " + f + " now, or they cannot log in!");
                }
                case 2 -> {
                    System.out.print("Name: ");
                    Customer c = bank.searchCustomer(sc.nextLine());
                    if (c != null) System.out.println("Found: " + c.getFirstName() + " " + c.getLastName());
                    else System.out.println("Not found.");
                }
                case 3 -> {
                    System.out.print("Name: ");
                    if (bank.deleteCustomer(sc.nextLine())) System.out.println("Deleted.");
                    else System.out.println("Failed.");
                }
                case 4 -> {
                    for (Customer c : bank.getAllCustomers()) {
                        String status = (c.getAccount() == null) ? "[NO ACCOUNT]" : "[Balance: $" + c.getAccount().getBalance() + "]";
                        System.out.println(c.getFirstName() + " " + c.getLastName() + " " + status);
                    }
                }
                case 5 -> {
                    System.out.print("Enter Customer First Name: ");
                    Customer c = bank.searchCustomer(sc.nextLine());
                    if (c != null) {
                        System.out.print("Enter Initial Deposit: $");
                        double bal = sc.nextDouble(); sc.nextLine();
                        c.setAccount(new Account(bal));
                        System.out.println("Account successfully created for " + c.getFirstName());
                    } else {
                        System.out.println("Customer not found.");
                    }
                }
                case 6 -> back = true;
            }
        }
    }

    private static void customerMenu() {
        System.out.print("Enter First Name to login: ");
        Customer c = bank.searchCustomer(sc.nextLine());
        
        if (c == null) {
            System.out.println("Access Denied: Customer not found.");
            return;
        }
        
        if (c.getAccount() == null) {
            System.out.println("Access Denied: " + c.getFirstName() + " has no account. Please see an Admin.");
            return;
        }

        boolean logout = false;
        while (!logout) {
            System.out.println("\n--- CUSTOMER MENU (" + c.getFirstName() + ") ---");
            System.out.println("1. Balance\n2. Deposit\n3. Withdraw\n4. Transfer\n5. Logout");
            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1 -> System.out.println("Balance: $" + c.getAccount().getBalance());
                case 2 -> {
                    System.out.print("Amount: ");
                    c.getAccount().deposit(sc.nextDouble()); sc.nextLine();
                }
                case 3 -> {
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble(); sc.nextLine();
                    if(!c.getAccount().withdraw(amt)) System.out.println("Insufficient funds!");
                }
                case 4 -> {
                    System.out.print("Recipient Name: ");
                    Customer rec = bank.searchCustomer(sc.nextLine());
                    if (rec != null && rec.getAccount() != null) {
                        System.out.print("Amount: ");
                        double amt = sc.nextDouble(); sc.nextLine();
                        if (c.getAccount().withdraw(amt)) {
                            rec.getAccount().deposit(amt);
                            System.out.println("Transfer Success.");
                        } else System.out.println("Insufficient funds.");
                    } else System.out.println("Recipient not found or has no account.");
                }
                case 5 -> logout = true;
            }
        }
    }
}