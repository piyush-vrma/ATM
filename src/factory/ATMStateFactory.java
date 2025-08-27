package factory;

import states.*;

public class ATMStateFactory {
    public static ATMState getATMState(ATMStateEnum atmStateEnum) {
        switch (atmStateEnum) {
            case Idle -> {
                return new IdleState();
            }
            case HasCard -> {
                return new HasCardState();
            }
            case ChooseOptions -> {
                return new ChooseOptionState();
            }
            case MoneyWithdrawal -> {
                return new MoneyWithdrawalState();
            }
            case ChangePin -> {
                return new ChangePinState();
            }
            case CheckBalance -> {
                return new CheckBalanceState();
            }
            case CollectMoney -> {
                return new CollectMoneyState();
            }
            default -> throw new IllegalStateException("Invalid State!!");
        }
    }
}
