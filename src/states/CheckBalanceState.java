package states;

import atm.ATM;

public class CheckBalanceState extends BaseATMState {
    @Override
    public void checkBalance(ATM atm) {
        int balance = atm.getCard().getBankAccount().getBalance();
        atm.display("Your bank balance is: " + balance + " Rs");
        transactionComplete(atm);
    }

    @Override
    public void transactionComplete(ATM atm) {
        atm.display("Check Balance Transaction Completed!");
        removeCard(atm);
    }

    @Override
    public void removeCard(ATM atm) {
        atm.display("Card removed!!");
        atm.display("Please collect your card.");
        atm.setAtmState(ATMStateEnum.Idle);
    }
}
