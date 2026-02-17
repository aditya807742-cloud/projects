import java.util.Scanner;

public class BankSimulator {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("-----Create your bank Account-----");
        
        System.out.print("Enter your account number: ");
        String accNo = scan.nextLine();

        System.out.print("Enter Account Holder name: ");
        String name = scan.nextLine();

        System.out.print("Enter account type(Savings/Current): ");
        String acType = scan.nextLine();
        
        BankAccount account = new BankAccount(accNo, name, acType);
    
        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Account Info");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scan.nextInt();
            
            switch (choice) {
                case 1: 
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scan.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scan.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 3:
                    System.out.println("Current Balance: " + account.getBalance());
                    break;

                case 4:
                    account.displayInfo();
                    break;

                case 5:
                    System.out.println("Thank you for using Bank Simulator.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);

        scan.close();
    }
}
