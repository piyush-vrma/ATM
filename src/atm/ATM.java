package atm;

import bank.Card;
import factory.ATMStateFactory;
import moneymanager.MoneyManager;
import states.ATMState;
import states.ATMStateEnum;

public class ATM {
    private Card card;
    private ATMState atmState;
    private MoneyManager moneyManager;

    public ATM() {
        moneyManager = MoneyManager.getInstance();
        setAtmState(ATMStateEnum.Idle);
    }

    public Card getCard() {
        return card;
    }

    public boolean canWithdrawAmount(int amount) {
        return moneyManager.canWithdrawAmount(amount);
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public ATMState getAtmState() {
        return atmState;
    }

    public void setAtmState(ATMStateEnum atmStateEnum) {
        try {
            this.atmState = ATMStateFactory.getATMState(atmStateEnum);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void display(String msg) {
        System.out.print("[ATM Display]: ");
        System.out.println(msg);
    }

    public MoneyManager getMoneyManager() {
        return moneyManager;
    }
}
