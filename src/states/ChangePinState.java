package states;

import atm.ATM;

public class ChangePinState extends BaseATMState {

    @Override
    public void changePin(ATM atm, String newPin) {
        if (newPin.length() <= 3 || newPin.length() > 6) {
            atm.display("Invalid pin length!!");
            atm.display("Please enter pin of 4-6 numbers.");
        } else {
            atm.getCard().changePin(newPin);
            transactionComplete(atm);
        }
    }

    @Override
    public void transactionComplete(ATM atm) {
        atm.display("ATM pin changed successfully!");
        removeCard(atm);
    }

    @Override
    public void removeCard(ATM atm) {
        atm.display("Card removed!!");
        atm.display("Please collect your card.");
        atm.setAtmState(ATMStateEnum.Idle);
    }
}
