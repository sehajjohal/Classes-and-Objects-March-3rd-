class BankAccount {

    // Attributes
    String accountNumber;
    double balance;

    // Method
    void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
    }
}

public class Main {

    public static void main(String[] args) {

        // Create BankAccount object
        BankAccount account1 = new BankAccount();

        // Assign values
        account1.accountNumber = "123456789";
        account1.balance = 2500.75;

        // Display account info
        account1.displayAccountInfo();
    }
}