package logic;

import java.util.ArrayList;

public class UnitDeck {
    private ArrayList<CardCounter> cardslnDeck;
    private String deckName;

    public UnitDeck(String deckName) {
        cardslnDeck = new ArrayList<>();
        setDeckName(deckName);
    }

    public ArrayList<CardCounter> getCardsInDeck() {
        return cardslnDeck;
    }

    public void setCardslnDeck(ArrayList<CardCounter> cardslnDeck) {
        this.cardslnDeck = cardslnDeck;
    }

    public String getDeckName() {
        return deckName;
    }

    public void setDeckName(String deckName) {
        if(deckName.isBlank()) {
            this.deckName = "Untitled Deck";
        }else {
            this.deckName = deckName;
        }
    }

    public void addCard(UnitCard newCard, int count) {
        if(count >= 1) {
            for(int i = 0; i < cardslnDeck.size(); i++) {
                if(cardslnDeck.get(i).getCard().equals(newCard)) {
                    cardslnDeck.get(i).setCount(cardslnDeck.get(i).getCount() + count);
                    return;
                }
            }
            CardCounter newCardCounter = new CardCounter(newCard,count);
            cardslnDeck.add(newCardCounter);
        }else {
            return;
        }
    }

    public void removeCard(UnitCard toRemove, int count) {
        if(count >= 1) {
            for(int i = 0; i < cardslnDeck.size(); i++) {
                if(cardslnDeck.get(i).getCard().equals(toRemove)) {
                    int newCount = cardslnDeck.get(i).getCount() - count;
                    if(newCount < 0) {
                        cardslnDeck.remove(cardslnDeck.get(i));
                    }else {
                        cardslnDeck.get(i).setCount(newCount);
                    }
                }
            }
            return;
        }else {
            return;
        }
    }

    public int cardCount() {
        int total = 0;
        for(int i = 0; i < cardslnDeck.size(); i++) {
            total = total + cardslnDeck.get(i).getCount();
        }
        return total;
    }

    public boolean existsInDeck(UnitCard card) {
        for (int i = 0; i < cardslnDeck.size(); i++) {
            if(cardslnDeck.get(i).getCard().equals(card)) {
                if(cardslnDeck.get(i).getCount() >= 1) {
                    return true;
                }else {
                    return false;
                }
            }
        }
        return false;
    }

    public boolean equals(UnitDeck other) {
        if(other.getDeckName().equals(deckName)) {
            return true;
        }
        return false;
    }
}
