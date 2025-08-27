package moneymanager.cashTypeChain;

import atm.ATM;
import moneymanager.CashType;
import moneymanager.MoneyManager;

public abstract class BaseCashHandler implements CashHandler {
    protected CashHandler nextCashHandler;

    protected void setNextCashHandler(CashHandler nextCashHandler) {
        this.nextCashHandler = nextCashHandler;
    }

    @Override
    public void handleCashWithdrawalRequest(int amount, ATM atm) {
        if (nextCashHandler != null) {
            nextCashHandler.handleCashWithdrawalRequest(amount, atm);
        }
    }

    protected int withdrawMoney(int amount, ATM atm, CashType cashType) {
        MoneyManager moneyManager = atm.getMoneyManager();

        int requiredNumberOfNotes = amount / cashType.getValue();
        int remainingAmount = amount % cashType.getValue();

        if (requiredNumberOfNotes > 0 && requiredNumberOfNotes <= moneyManager.getCashTypeCount(cashType)) {
            // if money manager has required number of cash notes
            // deduct notes from money manager and store it in atm box.
            moneyManager.withdrawCashType(cashType, requiredNumberOfNotes);
            moneyManager.updateWithdrawalAmount(cashType, requiredNumberOfNotes);

            // System.out.println("Note: " + cashType + " - " + requiredNumberOfNotes);
        } else {
            // deduct the current present notes from the money manager and send the remaining amount to the next cashHandler
            int currentPresentNumberOfNotes = moneyManager.getCashTypeCount(cashType);
            moneyManager.withdrawCashType(cashType, currentPresentNumberOfNotes);
            moneyManager.updateWithdrawalAmount(cashType, currentPresentNumberOfNotes);

            requiredNumberOfNotes -= currentPresentNumberOfNotes;
            remainingAmount += requiredNumberOfNotes * cashType.getValue();

            // System.out.println("Note: " + cashType + " - " + currentPresentNumberOfNotes);
        }

        // System.out.println("Remaining Amount " + remainingAmount);
        return remainingAmount;
    }
}
