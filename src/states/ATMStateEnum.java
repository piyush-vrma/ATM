package states;

public enum ATMStateEnum {
    Idle,
    HasCard,
    ChooseOptions,
    MoneyWithdrawal,
    CollectMoney,
    CheckBalance,
    ChangePin,
    // MoneyDeposit
}
