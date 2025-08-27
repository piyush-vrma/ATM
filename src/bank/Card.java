package bank;

public class Card {
    private final int cardNumber;
    private final String holderName;
    private final int cvv;
    private final BankAccount bankAccount;

    public Card(int cardNumber, String holderName, int cvv, BankAccount bankAccount) {
        this.cardNumber = cardNumber;
        this.holderName = holderName;
        this.cvv = cvv;
        this.bankAccount = bankAccount;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public int getBankBalance() {
        return bankAccount.getBalance();
    }

    public void withdrawMoney(int amount) {
        bankAccount.withdrawMoney(amount);
    }

    public int getCardNumber() {
        return cardNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public int getCvv() {
        return cvv;
    }

    public void changePin(String pin) {
        bankAccount.setTransactionPin(pin);
    }

    public boolean validatePin(String pin) {
        return bankAccount.validatePin(pin);
    }
}
