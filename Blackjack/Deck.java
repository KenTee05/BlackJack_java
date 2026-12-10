package Blackjack;
import java.util.ArrayList;

public class Deck {
    private ArrayList<Card> deck;

    public Deck() {

    }

    public void createDeck() {
        deck = new ArrayList<>();

        for (Card.Suit suit : Card.Suit.values()) {

            for (int value = 1; value <= 13; value++) {
                deck.add(new Card(suit, value));
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (Card card : this.deck) {
            sb.append(card.toString() + "\n");
        }

        return sb.toString();
    }
}