package states;

import atm.ATM;

import java.util.Scanner;

public class HasCardState extends BaseATMState {
    @Override
    public void validateCard(ATM atm) {
        atm.display("Validating Card...");
        atm.display("Please enter card pin.");
        Scanner scanner = new Scanner(System.in);
        String pin = scanner.nextLine();
        if (atm.getCard().validatePin(pin)) {
            atm.display("Card Validation Successful");
            atm.setAtmState(ATMStateEnum.ChooseOptions);
        } else {
            atm.display("Invalid Card!!");
            removeCard(atm);
        }
    }

    @Override
    public void removeCard(ATM atm) {
        atm.display("Card removed!!");
        atm.display("Please collect your card.");
        atm.setAtmState(ATMStateEnum.Idle);
    }
}
