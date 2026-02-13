import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Account account = new SavingsAccount(1234, 5000);

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (!account.validatePin(pin)) {
            System.out.println("Wrong PIN");
            return;
        }

        int choice;

        do {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            choice = sc.nextInt();

            try {
                if (choice == 1) {
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    ATMThread t = new ATMThread(account, amt, true);
                    t.start();
                    t.join();
                }
                else if (choice == 2) {
                    System.out.print("Enter amount: ");
                    double amt = sc.nextDouble();
                    ATMThread t = new ATMThread(account, amt, false);
                    t.start();
                    t.join();
                }
                else if (choice == 3) {
                    account.checkBalance();
                }
                else if (choice == 4) {
                    System.out.println("Thank you for using ATM");
                }
                else {
                    System.out.println("Invalid option");
                }

                FileUtil.save(account);

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } while (choice != 4);
    }
}