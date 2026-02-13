public class SavingsAccount extends Account {

    public SavingsAccount(int pin, double balance) {
        super(pin, balance);
    }

    //  DEPOSIT
    @Override
    public void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid amount.");

        balance += amount;

        //  SUCCESS MESSAGE (WRITE THIS LINE)
        System.out.println("Amount deposited successfully.");
        System.out.println("Current Balance: " + balance);
    }

    //  WITHDRAW
    @Override
    public void withdraw(double amount) {
        if (amount > balance)
            throw new ArithmeticException("Insufficient balance.");

        balance -= amount;

        //  SUCCESS MESSAGE (WRITE THIS LINE)
        System.out.println("Amount withdrawn successfully.");
        System.out.println("Remaining Balance: " + balance);
    }
}