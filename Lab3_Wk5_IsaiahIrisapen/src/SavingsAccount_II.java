public class SavingsAccount_II extends BankAccount_II {

    public SavingsAccount_II(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount < 50) {
            System.out.println("Cannot withdraw. Balance cannot fall below $50.");
        } else {
            super.withdraw(amount);
        }
    }
}
