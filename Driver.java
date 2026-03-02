package Banking;
import java.util.Scanner;

public class Driver {
    private static Scanner sc = new Scanner(System.in);
    private static Bank bank = new Bank("Adler Bank");

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n--- WELCOME TO " + bank.getBankName().toUpperCase() + " ---");
            System.out.println("1. Bank Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Select Role: ");
            int role = sc.nextInt();

            switch (role) {
                case 1 -> adminMenu();
                case 2 -> customerMenu();
                case 3 -> running = false;
                default -> System.out.println("Invalid choice.");
            }
        }
        System.out.println("System terminated.");
    }

    private static void adminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Customer\n2. Search/Display Customer\n3. Delete Customer\n4. Display All\n5. Create Account\n6. Back");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("First Name: "); String f = sc.nextLine();
                    System.out.print("Last Name: "); String l = sc.nextLine();
                    bank.addCustomer(f, l);
                    System.out.println("Customer Added.");
                }
                case 2 -> {
                    System.out.print("Enter First Name to Search: ");
                    Customer c = bank.searchCustomer(sc.nextLine());
                    if (c != null) System.out.println("Found: " + c.getFirstName() + " " + c.getLastName());
                    else System.out.println("Not found.");
                }
                case 3 -> {
                    System.out.print("Enter Name to Delete: ");
                    if (bank.deleteCustomer(sc.nextLine())) System.out.println("Deleted.");
                    else System.out.println("Failed.");
                }
                case 4 -> {
                    for (Customer c : bank.getAllCustomers()) 
                        System.out.println(c.getFirstName() + " " + c.getLastName());
                }
                case 5 -> {
                    System.out.print("Enter Customer First Name: ");
                    Customer c = bank.searchCustomer(sc.nextLine());
                    if (c != null) {
                        System.out.print("Initial Balance: ");
                        c.setAccount(new Account(sc.nextDouble()));
                        System.out.println("Account Created.");
                    }
                }
                case 6 -> back = true;
            }
        }
    }

    private static void customerMenu() {
        System.out.print("Enter your First Name to login: ");
        sc.nextLine(); // clear buffer
        Customer c = bank.searchCustomer(sc.nextLine());
        
        if (c == null || c.getAccount() == null) {
            System.out.println("Access Denied: No customer/account found.");
            return;
        }

        boolean back = false;
        while (!back) {
            System.out.println("\n--- CUSTOMER MENU (" + c.getFirstName() + ") ---");
            System.out.println("1. Balance Inquiry\n2. Deposit\n3. Withdraw\n4. Transfer\n5. Logout");
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> System.out.println("Balance: $" + c.getAccount().getBalance());
                case 2 -> {
                    System.out.print("Amount: ");
                    c.getAccount().deposit(sc.nextDouble());
                }
                case 3 -> {
                    System.out.print("Amount: ");
                    c.getAccount().withdraw(sc.nextDouble());
                }
                case 4 -> {
                    System.out.print("Recipient First Name: ");
                    sc.nextLine();
                    Customer recipient = bank.searchCustomer(sc.nextLine());
                    if (recipient != null && recipient.getAccount() != null) {
                        System.out.print("Amount to Transfer: ");
                        double amt = sc.nextDouble();
                        if (c.getAccount().withdraw(amt)) {
                            recipient.getAccount().deposit(amt);
                            System.out.println("Transfer Complete.");
                        }
                    }
                }
                case 5 -> back = true;
            }
        }
    }
}