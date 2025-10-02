import java.util.Scanner;

public class DriverMainClass_IsaiahIrisapen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.println("= Run 1: Creating Bank Accounts =");
        BankAccount_II[] accounts = new BankAccount_II[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter account number for Account " + (i + 1) + ": ");
            String accNo = scanner.nextLine();

            System.out.print("Enter initial balance for Account " + (i + 1) + ": ");
            double initialBalance = scanner.nextDouble();
            scanner.nextLine(); 

            accounts[i] = new SavingsAccount_II(accNo, initialBalance);
        }

        
        System.out.println("\n= Deposit into Account 1 =");
        System.out.println("Depositing $1000...");
        accounts[0].deposit(1000);
        System.out.println("New Balance: $" + accounts[0].getBalance());

        
        System.out.println("\n= Run 2: Withdraw $600 from Account 1 =");
        accounts[0].withdraw(600);
        System.out.println("New Balance: $" + accounts[0].getBalance());

        
        System.out.println("\n= Run 3: Withdraw $2500 from Account 1 =");
        accounts[0].withdraw(2500);
        System.out.println("New Balance: $" + accounts[0].getBalance());

        scanner.close();
    }
}
