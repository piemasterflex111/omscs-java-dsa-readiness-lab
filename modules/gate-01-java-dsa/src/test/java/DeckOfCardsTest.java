import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test stubs for DeckOfCards, Card, Rank, and Suit.
 * All methods currently assert that they throw UnsupportedOperationException.
 * Fill in real assertions after implementing the classes.
 */
@DisplayName("DeckOfCards")
class DeckOfCardsTest {

    @Test @DisplayName("Rank.getNumericValue - not yet implemented")
    void rankGetNumericValue_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> Rank.TWO.getNumericValue());
    }

    @Test @DisplayName("Suit.isRed - not yet implemented")
    void suitIsRed_notImplemented() {
        assertThrows(UnsupportedOperationException.class, () -> Suit.CLUBS.isRed());
    }

    @Test @DisplayName("Card constructor stores scaffold state")
    void cardConstructor_notImplemented() {
        assertDoesNotThrow(() -> new Card(Rank.TWO, Suit.CLUBS));
    }

    @Test @DisplayName("Card.getRank - not yet implemented")
    void cardGetRank_notImplemented() {
        var card = new Card(Rank.TWO, Suit.CLUBS);
        assertThrows(UnsupportedOperationException.class, card::getRank);
    }

    @Test @DisplayName("Card.getSuit - not yet implemented")
    void cardGetSuit_notImplemented() {
        var card = new Card(Rank.TWO, Suit.CLUBS);
        assertThrows(UnsupportedOperationException.class, card::getSuit);
    }

    @Test @DisplayName("Deck constructor creates an empty scaffold")
    void deckDefaultConstructor_notImplemented() {
        assertDoesNotThrow(DeckOfCards::new);
    }

    @Test @DisplayName("DeckOfCards dealCard - not yet implemented")
    void dealCard_notImplemented() {
        var deck = new DeckOfCards();
        assertThrows(UnsupportedOperationException.class, deck::dealCard);
    }

    @Test @DisplayName("DeckOfCards shuffle - not yet implemented")
    void shuffle_notImplemented() {
        var deck = new DeckOfCards();
        assertThrows(UnsupportedOperationException.class, deck::shuffle);
    }
}