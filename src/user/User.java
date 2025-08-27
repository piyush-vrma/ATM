package user;

import bank.Card;

public class User {
    private String name;
    private Card card;

    public User(String name) {
        this.name = name;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public String getName() {
        return name;
    }
}
