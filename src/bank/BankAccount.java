package bank;

public class BankAccount {
    private int balance;
    private String transactionPin;

    public BankAccount() {
        this.balance = 0;
        this.transactionPin = "";
    }

    public void withdrawMoney(int amount) {
        if (amount <= balance) {
            balance -= amount;
        } else throw new IllegalArgumentException("Insufficient Balance!!");
    }

    public void depositMoney(int amount){
        this.balance += amount;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public String getTransactionPin() {
        return transactionPin;
    }

    public void setTransactionPin(String transactionPin) {
        this.transactionPin = transactionPin;
    }

    public boolean validatePin(String transactionPin) {
        return this.transactionPin.equals(transactionPin);
    }
}
