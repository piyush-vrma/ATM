package states;

import atm.ATM;
import moneymanager.cashTypeChain.CashHandler;
import moneymanager.cashTypeChain.CashHandlerChainBuilder;

public class MoneyWithdrawalState extends BaseATMState {
    @Override
    public void withdrawMoney(ATM atm, int withdrawalAmount) {
        try {
            if (!atm.canWithdrawAmount(withdrawalAmount)) {
                System.out.println("Insufficient fund in the ATM Machine!!");
                transactionFailed(atm);
            } else if (atm.getCard().getBankBalance() < withdrawalAmount) {
                System.out.println("Insufficient fund in the your Bank Account!!");
                transactionFailed(atm);
            } else {
                atm.display("Withdrawing money...");

                // deduct money from bank account (Card)
                atm.getCard().withdrawMoney(withdrawalAmount);

                // deducting money from ATM Machine
                CashHandler cashHandler = CashHandlerChainBuilder.getCashHandlerChain();
                cashHandler.handleCashWithdrawalRequest(withdrawalAmount, atm);

                // collect money
                atm.setAtmState(ATMStateEnum.CollectMoney);
                atm.getAtmState().collectMoney(atm);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            transactionFailed(atm);
        }
    }

    @Override
    public void transactionFailed(ATM atm) {
        atm.display("Transaction Failed!!! :(");
        removeCard(atm);
    }

    @Override
    public void removeCard(ATM atm) {
        atm.display("Card removed!!");
        atm.display("Please collect your card.");
        atm.setAtmState(ATMStateEnum.Idle);
    }
}
