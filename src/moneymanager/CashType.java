package moneymanager;

public enum CashType {
    k2000(2000),
    k500(500),
    k200(200),
    k100(100);
    // k50

    final int value;

    CashType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
