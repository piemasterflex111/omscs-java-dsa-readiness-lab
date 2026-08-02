/**
 * DeckOfCards — exercises composition (Deck has-a list of Cards),
 * constructor chaining, and a shuffling exercise.
 * Demonstrates composition by storing Card values.
 */
public class DeckOfCards {

    private final java.util.List<Card> cards;
    private int position;

    // TODO: Implement default constructor (creates ordered 52-card deck)
    public DeckOfCards() {
        this(new java.util.ArrayList<>(), 0);
    }

    // TODO: Implement constructor with custom list composition
    private DeckOfCards(java.util.List<Card> cards, int position) {
        this.cards = new java.util.ArrayList<>(cards);
        this.position = position;
    }

    // TODO: Implement dealCard — returns Card at position and increments
    public Card dealCard() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }

    // TODO: Implement shuffle — scramble the card list
    public void shuffle() {
        throw new UnsupportedOperationException("TODO: student must implement");
    }
}