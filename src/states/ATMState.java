package states;

import atm.ATM;
import bank.Card;
import transactionOptions.TransactionType;

public interface ATMState {
    void insertCard(ATM atm, Card card);

    void validateCard(ATM atm);

    void chooseTransactionType(ATM atm, TransactionType type);

    void withdrawMoney(ATM atm, int withdrawalAmount);

    void collectMoney(ATM atm);

    void checkBalance(ATM atm);

    void changePin(ATM atm, String newPin);

    void transactionComplete(ATM atm);

    void cancelTransaction(ATM atm);

    void transactionFailed(ATM atm);

    void removeCard(ATM atm);
}
