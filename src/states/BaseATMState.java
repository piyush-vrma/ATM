package states;

import atm.ATM;
import bank.Card;
import transactionOptions.TransactionType;

public abstract class BaseATMState implements ATMState {
    @Override
    public void insertCard(ATM atm, Card card) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }

    @Override
    public void validateCard(ATM atm) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }

    @Override
    public void chooseTransactionType(ATM atm, TransactionType type) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }

    @Override
    public void withdrawMoney(ATM atm, int withdrawalAmount) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }

    @Override
    public void checkBalance(ATM atm) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }

    @Override
    public void changePin(ATM atm, String newPin) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }

    @Override
    public void transactionComplete(ATM atm) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }

    @Override
    public void cancelTransaction(ATM atm) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }

    @Override
    public void transactionFailed(ATM atm) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }

    @Override
    public void removeCard(ATM atm) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }

    @Override
    public void collectMoney(ATM atm) {
        System.out.println("OOPS!! Cannot perform this operation :(");
    }
}
