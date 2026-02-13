public class ATMThread extends Thread {

    private Account account;
    private double amount;
    private boolean isDeposit;

    public ATMThread(Account acc, double amt, boolean isDeposit) {
        this.account = acc;
        this.amount = amt;
        this.isDeposit = isDeposit;
    }

    public void run() {
        synchronized (account) {
            if (isDeposit)
                account.deposit(amount);
            else
                account.withdraw(amount);
        }
    }
}