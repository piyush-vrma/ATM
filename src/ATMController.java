import atm.ATM;
import bank.BankAccount;
import bank.Card;
import moneymanager.CashType;
import moneymanager.MoneyManager;
import states.*;
import transactionOptions.TransactionType;
import user.User;

import java.util.Scanner;

public class ATMController {
    private ATM atm;
    private Card card;
    Scanner scanner;

    public ATMController() {
        atm = new ATM();
        scanner = new Scanner(System.in);
        init();
    }

    private void init() {
        // create bank account
        BankAccount bankAccount = new BankAccount();
        bankAccount.setTransactionPin(PIN);
        bankAccount.setBalance(BANK_BALANCE);

        // create card
        this.card = new Card(
                CARD_NUMBER,
                USER_NAME,
                CVV,
                bankAccount
        );

        // create User
        User user = new User(USER_NAME);
        user.setCard(this.card);

        // User --> Has --> Card --> Has --> BankAccount

        MoneyManager moneyManager = atm.getMoneyManager();
        moneyManager.depositCashType(CashType.k2000, 3);
        moneyManager.depositCashType(CashType.k500, 6);
        moneyManager.depositCashType(CashType.k200, 9);
        moneyManager.depositCashType(CashType.k100, 12);

        System.out.println("Total cash in ATM: "+moneyManager.getTotalCashInATM());
        // ATM now has Rs: 12_000
    }

    public void startTransaction() {
        ATMState atmState = atm.getAtmState();

        if (atmState instanceof IdleState) {
            atmState.insertCard(atm, card);

            boolean runLoop = true;
            while (runLoop) {
                atmState = atm.getAtmState();
                if (atmState instanceof ChooseOptionState) {
                    System.out.println("Choose options: ");
                    System.out.println("1. Change Pin");
                    System.out.println("2. Money Withdrawal");
                    System.out.println("3. Check Balance");

                    int option = scanner.nextInt();
                    scanner.nextLine(); // ✅ consume leftover newline

                    switch (option) {
                        case 1 -> atmState.chooseTransactionType(atm, TransactionType.ChangePin);
                        case 2 -> atmState.chooseTransactionType(atm, TransactionType.MoneyWithdrawal);
                        case 3 -> atmState.chooseTransactionType(atm, TransactionType.CheckBalance);
                        default -> atm.display("Option: " + option + " is Invalid, Please choose correct option!!");
                    }

                } else if (atmState instanceof ChangePinState) {
                    System.out.println("Please enter a new 4 digit PIN");
                    String pin = scanner.nextLine(); // ✅ now works correctly
                    if (!pin.isBlank() && pin.length() == 4) {
                        atmState.changePin(atm, pin);
                    } else {
                        atm.display("Invalid PIN, Please enter correct PIN of length 4 chars!!");
                    }
                } else if (atmState instanceof MoneyWithdrawalState) {
                    atm.display("Please enter money to withdraw from the ATM!!");
                    int withdrawalAmount = scanner.nextInt();
                    scanner.nextLine(); // ✅ consume leftover newline
                    if (withdrawalAmount > 0) {
                        atmState.withdrawMoney(atm, withdrawalAmount);
                    } else {
                        atm.display("Please enter valid amount!!!");
                    }
                } else if (atmState instanceof CheckBalanceState) {
                    atmState.checkBalance(atm);
                } else if (atmState instanceof IdleState) {
                    runLoop = false;
                }
            }

        } else {
            System.out.println("ATM is not in Idle State, Cannot start transaction!!");
        }
    }


    private String PIN = "1234";
    private int BANK_BALANCE = 4500;
    private String USER_NAME = "Tony Stark";
    private int CVV = 777;
    private int CARD_NUMBER = 987654321;
}
