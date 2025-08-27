package moneymanager.cashTypeChain;

import atm.ATM;
import moneymanager.CashType;

public class OneHundredHandler extends BaseCashHandler {
    @Override
    public void handleCashWithdrawalRequest(int amount, ATM atm) {
        int remainingAmount = withdrawMoney(amount, atm, CashType.k100);

        if (remainingAmount != 0) {
            throw new IllegalStateException("Insufficient Money in the ATM!!");
        }
    }
}
