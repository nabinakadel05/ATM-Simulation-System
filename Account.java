import java.io.Serializable;

public abstract class Account implements ATMOperations, Serializable {

    private int pin;          // Encapsulation
    protected double balance; // Used by child class

    public Account(int pin, double balance) {
        this.pin = pin;
        this.balance = balance;
    }

    public boolean validatePin(int inputPin) {
        return pin == inputPin;
    }

    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
}