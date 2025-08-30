package BankOperations;

import Account.Account;
import java.io.*;
import java.util.Scanner;
import static Bank.Bank.*;

public class Bankoperations {
    private static Scanner sc=new Scanner(System.in);
    private static final String FILE_NAME = "accounts.csv";

    public static void createAccount(){
        System.out.println("Enter the AccountNumber");
        int accountNumber=sc.nextInt();
        sc.nextLine();

        System.out.println("Enter account Holder Name");
        String holderName=sc.nextLine();

        System.out.println("Enter Amount");
        double balance=sc.nextDouble();

        accounts.put(accountNumber,new Account(accountNumber,holderName,balance));
        System.out.println("Account created successfully");
        saveAccounts();
    }

    public static void deposit(){
        Account acc = findAccount();
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble();
            acc.deposit(amt);
            System.out.println("Deposit successful!");
            saveAccounts();
        }

    }

    public static void withdraw(){
        Account acc = findAccount();
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble();
            acc.withdraw(amt);
            saveAccounts();
        }

    }
    public static void transfer(){
        System.out.print("Enter your account number: ");
        int fromAcc = sc.nextInt();
        System.out.print("Enter target account number: ");
        int toAcc = sc.nextInt();
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();

        Account acc1 = accounts.get(fromAcc);
        Account acc2 = accounts.get(toAcc);
        if (acc1 != null && acc2 != null) {
            acc1.transfer(acc2, amt);
            System.out.println("Transfer successful!");
            saveAccounts();
        } else {
            System.out.println("One or both accounts not found!");
        }

    }
    public static void balanceEnquiry(){
        Account acc=findAccount();
        if(acc!=null){
            System.out.println("Balance: "+acc.getBalance());
        }

    }
    public static void transactionHistory(){
        Account acc=findAccount();
        if(acc!=null){
            acc.showTransactions();
        }
    }

    private static Account findAccount() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();
        Account acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
        }
        return acc;
    }


    //Saving accounts and transactions into CSV
    public static void saveAccounts() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Account acc : accounts.values()) {
                // Saving account info
                pw.println(acc.getAccountNumber() + "," + acc.getHolderName() + "," + acc.getBalance());

                // Saving each transaction in same file
                for (String txn : acc.getTransactions()) {
                    pw.println("T," + acc.getAccountNumber() + "," + txn);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Loading accounts and transactions from CSV
    public static void loadAccounts() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            Account currentAcc = null;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 3);

                if (!parts[0].equals("T")) {
                    int accNo = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    double balance = Double.parseDouble(parts[2]);
                    currentAcc = new Account(accNo, name, balance);
                    accounts.put(accNo, currentAcc);
                } else {
                    // Transaction line (T,accNo,txnText)
                    int accNo = Integer.parseInt(parts[1]);
                    String txn = parts[2];
                    Account acc = accounts.get(accNo);
                    if (acc != null) {
                        acc.getTransactions().add(txn);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

}}
