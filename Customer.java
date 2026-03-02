package Banking;

// Adding this import explicitly can sometimes help IDEs resolve the type

public class Customer {
    private String firstName;
    private String lastName;
    private Account account; // The compiler needs to see Account.java to resolve this

    public Customer(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }
}