package Account;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private int accountNumber;
    private String holderName;
    private double balance;

    private List<String> transactions;      //using for transactions History
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.transactions = new ArrayList<>();

        this.transactions.add(timestamp()+ " Account created with balance: "+balance);        //Adds first record
    }
    private String timestamp() {
        return LocalDateTime.now().format(formatter);
    }
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getTransactions() {
        return transactions;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(timestamp()+ " Deposited: " + amount + " | New Balance: " + balance);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            System.out.println(" Insufficient balance!");
            return false;
        }
        balance -= amount;
        transactions.add(timestamp()+ " Withdrew: " + amount + " | New Balance: " + balance);
        return true;
    }

    public void transfer(Account target, double amount) {
        if (withdraw(amount)) {
            target.deposit(amount);
            transactions.add(timestamp()+ " Transferred: " + amount + " to " + target.getHolderName());
        }
    }

    public void showTransactions() {
        System.out.println("Transaction History for " + holderName + ":");
        transactions.forEach(System.out::println);
    }

}
