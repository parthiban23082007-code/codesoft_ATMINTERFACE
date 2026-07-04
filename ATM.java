import java.util.Scanner;

class ATM {
    private BankAccount account;
    Scanner sc = new Scanner(System.in);

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void menu() {

        while (true) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;

                case 2:
                    System.out.print("Enter Deposit Amount: ");
                    double dep = sc.nextDouble();
                    deposit(dep);
                    break;

                case 3:
                    System.out.print("Enter Withdraw Amount: ");
                    double with = sc.nextDouble();
                    withdraw(with);
                    break;

                case 4:
                    System.out.println("Thank You for Using ATM.");
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: ₹" + account.getBalance());
    }

    public void deposit(double amount) {
        account.deposit(amount);
    }

    public void withdraw(double amount) {
        account.withdraw(amount);
    }
}