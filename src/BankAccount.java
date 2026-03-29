public class BankAccount {
    private double balance;
    public double amount;

    public BankAccount(double balance)
    {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double amount) {
        if(amount> 0) {
            this.amount = balance;
        }
        else {
            System.out.println("No t updates balance in negative" + amount);
        }
    }
}
