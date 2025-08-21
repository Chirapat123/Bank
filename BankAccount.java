public class BankAccount {

    private int balance = 0;
    
    public synchronized void deposit(double amount) {
        balance++;
    }

    public synchronized void withdraw(double amount) {
        if(balance>0) balance--;
    }
    
    public double getBalance(){
        return this.balance;
    }

}