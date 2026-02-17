
class BankAccounts{
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;

    public BankAccounts(String accountNumber, String accountHolderName, String accountType) {
        this(accountNumber, accountHolderName, accountType, 0.0);
    }

    public BankAccounts(String accountNumber, String accountHolderName, String accountType, double balance){
        
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;

        if (accountType.equalsIgnoreCase("Savings") ||
            accountType.equalsIgnoreCase("Current")) {
                this.accountType = accountType;
            }
        else {
            System.out.println("Invalid account type! Default Savings");
            this.accountType = "Savings";
        }
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
    
    public void deposit(double amount){
        if (amount <= 0) {
            System.out.println("Invalid amount! Deposit must be more than 0.");
            return;
        }
        balance += amount;
        System.out.println("Deposit successful: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Withdraw must be greater than 0");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }
        if (accountType.equalsIgnoreCase("Savings")){
            if (balance - amount < 1000) {
                System.out.println("Cannot withdraw! Saving account must maintain balance of 1000.");
                return;
            }
        }
        balance -= amount;
        System.out.println("Withdrawal amount: " + amount);
    }
    public double getBalance() {
        return balance;
    }

    // Display account info
    public void displayInfo() {
        System.out.println("\n----- Account Details -----");
        System.out.println("Account Number   : " + accountNumber);
        System.out.println("Account Holder   : " + accountHolderName);
        System.out.println("Account Type     : " + accountType);
        System.out.println("Current Balance  : " + balance);
        System.out.println("----------------------------");
    }
}


