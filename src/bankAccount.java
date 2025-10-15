import java.util.Scanner;
public class bankAccount {

    static int accountNumber = 1000;
    static String accountHolderName;
    static double balance = 0.0;
    static final double minBalance = 1000.0;

    static Scanner sc = new Scanner(System.in);

    static void createAccount(){
        sc.nextLine();
        System.out.println("Enter your name:");
        accountHolderName = sc.nextLine();

        System.out.println("Enter your amount(Minimum amount 1000):");
        double amount = sc.nextDouble();

        if(amount >= minBalance){
            accountNumber++;
            balance = amount;
            System.out.println("Bank account created successfully!");
            printAccountDetails();
        } else {
            System.out.println("Minimum deposit amount should be 1000 to create an bank account.");
        }
    }

    static void depositAmount() {
        System.out.println("Enter your amount:");
        double amount = sc.nextDouble();

        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposit successful!");
            printAccountDetails();
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    static void withdrawAmount(){
        System.out.println("Enter your amount:");
        double amount = sc.nextDouble();

        if(amount > 0 && balance - amount >= minBalance){
            balance -= amount;
            System.out.println("Amount withdrawn successfully!");
            printAccountDetails();
        } else  {
            System.out.println("You cannot withdraw that amount. Minimum balance of ₹1000 must be maintained.");
        }
    }

    static void checkBalance(){
        System.out.println("Your bank account balance is: ₹"+balance);
    }

    static void printAccountDetails(){
        System.out.println("\n_____Account Details_____");
        System.out.println("Account holder name: "+accountHolderName);
        System.out.println("Account number: "+accountNumber);
        System.out.println("Current balance amount: ₹"+balance);
        System.out.println("____________________________\n");
    }

    public static void main(String[] args){

        while (true){
        System.out.println("Welcome");
        System.out.println("1. Create account");
        System.out.println("2. Deposit amount");
        System.out.println("3. Withdraw amount");
        System.out.println("4. Check balance");
        System.out.println("5. Exit");
        System.out.println("Please enter your choice:");

        int choice = sc.nextInt();

        switch (choice){
            case 1:
                createAccount();
                break;
            case 2:
                 depositAmount();
                 break;
            case 3:
                withdrawAmount();
                break;
            case 4:
                checkBalance();
                break;
            case 5:
                System.out.println("Thank you!");
                System.exit(0);
            default:
                System.out.println("Invalid input");

            }
        }
    }
}
