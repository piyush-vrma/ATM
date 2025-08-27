package states;

import atm.ATM;
import bank.Card;

public class IdleState extends BaseATMState{
    @Override
    public void insertCard(ATM atm, Card card) {
        atm.display("Card Inserted");
        atm.display("Checking card details...");
        atm.setCard(card);
        atm.setAtmState(ATMStateEnum.HasCard);
        atm.getAtmState().validateCard(atm);
    }
}
