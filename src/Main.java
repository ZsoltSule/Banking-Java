import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int balance = 100;

        boolean running = true;

        while(running){
            System.out.println("Choose 1 to deposit money, 2 to withdraw money, 3 to show balance and 0 to exit");
            int input = scanner.nextInt();
            switch(input){
                case 0 :
                    System.out.println("Thanks for using our banking application");
                    running = false;
                    break;
                case 1 :
                    System.out.println("Enter an amount you would like to deposit");
                    int amountDep = scanner.nextInt();
                    balance = deposit(balance, amountDep);
                    System.out.println("You deposited " + amountDep + "$ now you have " + balance + "$");
                    break;
                case 2 :
                    System.out.println("Enter an amount you would like to withdraw");
                    int amountWith = scanner.nextInt();
                    if (amountWith > balance) {
                        System.out.println("Insufficient funds! You only have " + balance + "$");
                    }
                    else {
                        balance = withdraw(balance, amountWith);
                        System.out.println("You withdrew " + amountWith + "$ now you have " + balance + "$");
                    }
                    break;
                case 3 :
                    System.out.println("You have " + showBalance(balance) + "$");
                    break;
                default:
                    System.out.println("Invalid input");
                    break;
            }
        }
        scanner.close();
    }
    static int deposit(int balance, int amount){
        return balance + amount;
    }
    static int withdraw(int balance, int amount){
        return balance - amount;
    }
    static int showBalance(int balance){
        return balance;
    }
}