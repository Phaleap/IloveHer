package Review3;

import java.util.Scanner;

class BankAccount{
    String accountHolder;
    double balance;
    BankAccount(String accountHolder, double balance){
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: $" + amount);
    }
    void withdraw(double amount){
        if(amount <= balance){
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        }else{
            System.out.println("Insufficient balance!");
        }
    }
    void display(){
        System.out.println("Account holder: "+accountHolder);
        System.out.println("Balance: $" + balance);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount("Spencer", 100);
        int choice;
        do{
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            choice = scanner.nextInt();
            if (choice == 1) {
                System.out.print("Enter amount: ");
                double amount = scanner.nextDouble();
                account.deposit(amount);
            }
            else if (choice == 2) {
                System.out.print("Enter amount: ");
                double amount = scanner.nextDouble();
                account.withdraw(amount);
            }
            else if (choice == 3) {
                account.display();
            }
        } while(choice != 4);
        System.out.println("Program ended!");
        scanner.close();
    }
}
