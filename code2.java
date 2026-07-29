class code2 {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0)
            balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0)
            System.out.println("Invalid Amount");
        else if (amount > balance)
            System.out.println("Insufficient Balance");
        else
            balance -= amount;
    }

    public void checkBalance() {
        System.out.println("Balance = " + balance);
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount(1001, "Amit", 5000);

        b.deposit(1000);
        b.withdraw(2000);
        b.checkBalance();
    }
}