package Bank;

import Account.Account;
import java.util.HashMap;
import java.util.Scanner;
import static BankOperations.Bankoperations.*;

public class Bank {
    public static HashMap<Integer, Account> accounts=new HashMap<>();

    private static Scanner sc=new Scanner(System.in);

    public static void main(String[] args) {
        loadAccounts();
        while (true){
            System.out.println(" Banking Menu ");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Balance Inquiry");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice){
                case 1:createAccount();
                        break;
                case 2:deposit();
                    break;
                case 3:withdraw();
                    break;
                case 4:transfer();
                    break;
                case 5:balanceEnquiry();
                    break;
                case 6:transactionHistory();
                    break;
                case 7 : {
                    saveAccounts();
                    System.out.println("Exiting...");
                    return;
                }
                default : System.out.println("Invalid choice!");
            }
        }
    }
}
