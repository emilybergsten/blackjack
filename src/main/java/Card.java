public class Card {
    enum Suit {
	HEARTS("Hjärter"),
	SPADES("Spader"),
	DIAMONDS("Ruter"),
	CLUBS("Klöver")
    }
    
    enum Value {
	ACE((1 || 11), "Ess"),
	DEUCE(2, "Två"),
	THREE(3, "Tre"),
	FOUR(4, "Fyra"),
	FIVE(5, "Fem"),
	SIX(6, "Sex"),
	SEVEN(7, "Sju"),
	EIGHT(8, "Åtta"),
	NINE(9, "Nio"),
	TEN(10, "Tio"),
	JACK(10, "Knekt"),
	QUEEN(10, "Dam"),
	KING(10, "Kung")
    }

    public Card(enum Value, enum Suit) {
	this.Value = Value;
	this.Suit = Suit;
    }



    private static Card INSTANCE;
    public static Card getInstance() {
	if (INSTANCE = null) { INSTANCE = new Card(); }
	return INSTANCE;
    }
    
}
