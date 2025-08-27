package moneymanager.cashTypeChain;

public class CashHandlerChainBuilder {
    public static CashHandler getCashHandlerChain() {
        BaseCashHandler k2000 = new TwoThousandHandler();
        BaseCashHandler k500 = new FiveHundredHandler();
        BaseCashHandler k200 = new TwoHundredHandler();
        BaseCashHandler k100 = new OneHundredHandler();

        k2000.setNextCashHandler(k500);
        k500.setNextCashHandler(k200);
        k200.setNextCashHandler(k100);

        return k2000;
    }
}
