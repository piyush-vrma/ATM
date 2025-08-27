package moneymanager.cashTypeChain;

import atm.ATM;
import moneymanager.CashType;

public class TwoHundredHandler extends BaseCashHandler {
    @Override
    public void handleCashWithdrawalRequest(int amount, ATM atm) {
        int remainingAmount = withdrawMoney(amount, atm, CashType.k200);

        if (remainingAmount != 0)
            super.handleCashWithdrawalRequest(remainingAmount, atm);
    }
}
