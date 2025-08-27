package states;

import atm.ATM;
import transactionOptions.TransactionType;

public class  ChooseOptionState extends BaseATMState {
    @Override
    public void chooseTransactionType(ATM atm, TransactionType type) {
        switch (type) {
            case ChangePin -> {
                atm.setAtmState(ATMStateEnum.ChangePin);
            }
            case MoneyWithdrawal -> {
                atm.setAtmState(ATMStateEnum.MoneyWithdrawal);
            }
            case CheckBalance -> {
                atm.setAtmState(ATMStateEnum.CheckBalance);
            }
            default -> throw new IllegalStateException("Invalid Transaction type!!");
        }
    }
}
