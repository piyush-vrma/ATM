package moneymanager;

import java.util.HashMap;
import java.util.Map;

public class MoneyManager {
    private final Map<CashType, Integer> atmCash;
    private int totalCashInATM;
    private Map<CashType, Integer> withdrawalAmount;

    private MoneyManager() {
        atmCash = new HashMap<>();
        withdrawalAmount = new HashMap<>();
        totalCashInATM = 0;
    }

    private static class Holder {
        private static final MoneyManager instance = new MoneyManager();
    }

    public static MoneyManager getInstance() {
        return Holder.instance;
    }

    public Integer getCashTypeCount(CashType cashType) {
        return atmCash.get(cashType);
    }

    public int getTotalCashInATM() {
        return totalCashInATM;
    }

    public void depositCashType(CashType cashType, int count) {
        atmCash.compute(cashType, (ct, c) -> {
            if (c == null) {
                c = count;
            } else {
                c += count;
            }
            totalCashInATM += (cashType.getValue() * count);
            return c;
        });
    }

    public void withdrawCashType(CashType cashType, int count) {
        atmCash.computeIfPresent(cashType, (ct, c) -> {
            if (count > 0 && count <= c) {
                c -= count;
                totalCashInATM -= (cashType.getValue() * count);
            } else {
                System.out.println("Insufficient Cash in ATM!!!");
            }
            return c;
        });
    }

    public boolean canWithdrawAmount(int amount) {
        return this.totalCashInATM >= amount;
    }

    public void clearWithdrawalAmount() {
        withdrawalAmount.clear();
    }

    public void updateWithdrawalAmount(CashType cashType, int count) {
        withdrawalAmount.compute(cashType, (ct, c) -> {
            if (c == null) {
                c = count;
            } else {
                c += count;
            }
            return c;
        });
    }

    public Map<CashType, Integer> getWithdrawalAmount() {
        return withdrawalAmount;
    }
}
