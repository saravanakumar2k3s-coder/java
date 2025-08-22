public class BankAccount {
   
    private String accountNumber;
    private String accountHolderName;
    private float  balance;


    public BankAccount(String accountNumber, String accountHolderName, float  initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    public void deposit(float  amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: Rs." + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(float  amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: Rs." + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: Rs." + balance);
        System.out.println("----------------------------");
    }

   
    public static void main(String[] args) {
       
        BankAccount account = new BankAccount("123456789", "Saravanakumar", 1000.0);

        
        account.displayBalance();
        account.deposit(500.0);
        account.withdraw(200.0);
        account.withdraw(2000.0); 
        account.displayBalance();
    }
}
