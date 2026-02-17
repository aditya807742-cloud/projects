import java.util.ArrayList;
import java.util.Scanner;

public class BankManager {
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        ArrayList<BankAccounts> accounts = new ArrayList<>();

        accounts.add(new BankAccounts("ACC001", "Aditya", "Savings"));
        accounts.add(new BankAccounts("ACC002", "Sameer", "Current"));
        accounts.add(new BankAccounts("ACC003", "Ankit", "Savings"));

        int choice;
        do{
            System.out.println("\n===== BANK MENU =====");
            System.out.println("0. Create New Account");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display All Accounts");
            System.out.println("5. Display One Account (by number)");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 0:
                    System.out.print("Enter Account Number: ");
                    String newAccNo = scan.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String name = scan.nextLine();

                    System.out.print("Enter Account Type(Savings/Current)" );
                    String type = scan.nextLine();

                    accounts.add(new BankAccounts(newAccNo, name, type));
                    System.out.println("Account created successfully.");
                    break;
                
                case 1: 
                    System.out.print("Enter account number: ");
                    String dipAcc = scan.nextLine();

                    
                    BankAccounts depositAccount = findAccountByNumber(accounts, dipAcc);
                    
                    if (depositAccount == null) {
                        System.out.println("Account not found!");
                    } else {
                        System.out.print("Enter deposit amount: ");
                        double amount = scan.nextDouble();
                        depositAccount.deposit(amount);
                    }
                    break;
                
                case 2:
                    System.out.print("Enter account number: ");
                    String withAcc = scan.nextLine();
                    
                    BankAccounts withdrawAccount = findAccountByNumber(accounts, withAcc);

                    if (withdrawAccount == null) {
                        System.out.println("Account not found");
                    } else {
                        System.out.println("Enter withdrawal amount: ");
                        double amount = scan.nextDouble();
                        withdrawAccount.withdraw(amount);
                    }
                    break;

                case 3: 
                    System.out.print("Enter Account Number: ");
                    String balAcc = scan.nextLine();

                    BankAccounts balanceAccount = findAccountByNumber(accounts, balAcc);

                    if (balanceAccount == null) {
                        System.out.println("Account not found!");
                    } else {
                        System.out.println("Current Balance: " + balanceAccount.getBalance());
                    }
                    break;

                case 4:
                    if (accounts.isEmpty()) {
                        System.out.println("No accounts available.");
                    } else {
                        for (BankAccounts acc : accounts) {
                            acc.displayInfo();
                        }
                    }
                    break;
                
                case 5:
                    System.out.println("Enter Account Number: ");
                    String oneAcc = scan.nextLine();

                    BankAccounts singleAccount = findAccountByNumber(accounts, oneAcc);
                    if (singleAccount == null) {
                        System.out.println("Account not found!");
                    } else {
                        singleAccount.displayInfo();
                    }
                    break;
                
                case 6:
                    System.out.println("Exiting system...");
                    break;
                
                default:
                    System.out.println("Invalid choice.");
            }
        } while(choice != 6);

        scan.close();
        
    }
    
    private static BankAccounts findAccountByNumber(ArrayList<BankAccounts> accounts, String number) {
        for (BankAccounts acc : accounts) {
            if (acc.getAccountNumber().equalsIgnoreCase(number)) {
                return acc;
            }
        }
        return null;
    }    
}
