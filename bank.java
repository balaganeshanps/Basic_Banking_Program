import java.util.Scanner;

public class bank {
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        // Java Banking Programming For Beginners
        // Declare variables

        double balance = 0;
        boolean isRunning = true;
        int choice;

        // Display Menu
        while (isRunning) {
            System.out.println("---------------");
            System.out.println("Banking program");
            System.out.println("---------------");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("---------------");

            // Get and Process Users Choice
            System.out.print("Enter your choice (1-4) : ");
            choice = scan.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance = balance + deposit();
                case 3 -> balance = balance - withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("Invalid");
            }

        }
        // Exit Message.
        System.out.println("---------------------------");
        System.out.println("Thank You ! Have a nice day");
        System.out.println("---------------------------");
    }
        // ShowBalance()
        static void showBalance (double balance)
        {
            System.out.printf("Rs %.2f\n",balance);
        }

        // Deposit()
        static double deposit () {
            double amount;
            System.out.print("Enter an amount to be deposited : ");
            amount = scan.nextDouble();

            if (amount < 0){
                System.out.println("Amount can't be negative");
                return 0;
            }
            else{
                return amount;
            }

        }

        // Withdraw()
        static double withdraw (double balance) {

        double amount;
        System.out.println("Enter an amount to be withdraw : ");
        amount = scan.nextDouble();

            if(amount > balance){
                System.out.println("Insufficient Balance");
                return 0;
            }
            else if (amount < 0){
                System.out.println("Amount can't be negative");
                return 0;
            }
            else{
                return amount;
            }
        }

    }