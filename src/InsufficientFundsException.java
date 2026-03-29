public class InsufficientFundsException extends Exception{
    public InsufficientFundsException(double amount, double balance)
    {
        if (amount > balance)
        {
            System.out.println("Insuffecient Balance");
        }
    }

    public InsufficientFundsException(String insufficientBalance) {
    }
}
