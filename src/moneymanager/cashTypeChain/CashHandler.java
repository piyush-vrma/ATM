package moneymanager.cashTypeChain;

import atm.ATM;

public interface CashHandler {
    void handleCashWithdrawalRequest(int amount, ATM atm);
}
