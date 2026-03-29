public class Wallet  {

    double balance;
    double amount;

    public Wallet()
    {
        super();
        this.balance = balance;
        this.amount = amount;

    }

    public void deposit(int amount)
    {
        if (amount > 0)
        {
            balance = balance + amount;
        }
        System.out.println("deposit amount :" + balance);
    }

    public void withdraw(int amount) throws InsufficientFundsException
    {
        if(amount > balance)
        {
            throw new InsufficientFundsException("Insufficient balance");
        }
        else {
            balance = balance - amount;
            System.out.println("Remaining balance" + balance);
        }
    }

}
