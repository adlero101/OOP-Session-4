package Banking;
import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers = new ArrayList<>(); 
    private String bankName; 
    private int numberOfCustomers; 

    public Bank(String bankName) {
        this.bankName = bankName;
        this.numberOfCustomers = 0;
    }
    
    public void addCustomer(String f, String l){
        Customer newCust = new Customer(f, l);
        // Defaulting to a $0 account so the customer can actually log in immediately
        newCust.setAccount(new Account(0.0)); 
        customers.add(newCust);
        numberOfCustomers++;
    }
    
    public int getNumberOfCustomers(){
        return customers.size();
    }
    
    public String getBankName() {
        return bankName;
    }
        
    public Customer searchCustomer(String firstName) {
        for (Customer c : customers) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                return c;
            }
        }
        return null;
    }

    public boolean deleteCustomer(String firstName) {
        Customer c = searchCustomer(firstName);
        if (c != null) {
            customers.remove(c);
            numberOfCustomers--; 
            return true;
        }
        return false;
    }

    public ArrayList<Customer> getAllCustomers() {
        return customers;
    }
}