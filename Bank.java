package Banking;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers = new ArrayList<>(); 
    private String bankName; 
    // FIXED: Removed 'static'. Each bank should track its own count.
    private int numberOfCustomers; 

    public Bank(String bankName) {
        this.bankName = bankName;
        this.numberOfCustomers = 0;
    }
    
    public void addCustomer(String f, String l){
        customers.add(new Customer(f, l));
        numberOfCustomers++;
    }
    
    public int getNumberOfCustomers(){
        // Using the ArrayList size is more reliable than a manual counter
        return customers.size();
    }
    
    public Customer getCustomer(int index){
        return customers.get(index);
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
            // Don't forget to decrement your manual counter if you use one
            numberOfCustomers--; 
            return true;
        }
        return false;
    }

    public ArrayList<Customer> getAllCustomers() {
        return customers;
    }
}