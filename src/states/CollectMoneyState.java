package states;

import atm.ATM;
import moneymanager.CashType;

import java.util.Map;

public class CollectMoneyState extends BaseATMState {
    @Override
    public void collectMoney(ATM atm) {
        atm.display("Please collect your money from the cash box!!");
        Map<CashType, Integer> withdrawAmount = atm.getMoneyManager().getWithdrawalAmount();
        atm.display("---------------------------------------------");
        withdrawAmount.forEach(((cashType, count) -> {
            atm.display("CashType: " + cashType.getValue() + "Rs, Number of notes: " + count);
        }));
        atm.display("---------------------------------------------");

        // clear the atm withdrawal box after money collection
        atm.getMoneyManager().clearWithdrawalAmount();
        transactionComplete(atm);
    }

    @Override
    public void transactionComplete(ATM atm) {
        atm.display("Money Collected successfully!");
        atm.display("Money debited from your bank!");
        removeCard(atm);
    }

    @Override
    public void removeCard(ATM atm) {
        atm.display("Card removed!!");
        atm.display("Please collect your card.");
        atm.setAtmState(ATMStateEnum.Idle);
    }
}
