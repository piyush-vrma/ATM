package moneymanager.cashTypeChain;

import atm.ATM;
import moneymanager.CashType;
import moneymanager.MoneyManager;

public class TwoThousandHandler extends BaseCashHandler {
    @Override
    public void handleCashWithdrawalRequest(int amount, ATM atm) {
        // Clear previous withdrawal amount box before fresh withdrawal request
        MoneyManager moneyManager = atm.getMoneyManager();
        moneyManager.clearWithdrawalAmount();

        // withdraw money and ask for remainingAmount, if we have left with some amount, move to next handler in the chain
        int remainingAmount = withdrawMoney(amount, atm, CashType.k2000);

        if (remainingAmount != 0)
            super.handleCashWithdrawalRequest(remainingAmount, atm);
    }
}
