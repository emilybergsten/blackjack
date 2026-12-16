public class Card {
	public Value value;
	public Suit suit;

    public Card(Suit suit, Value value) {
		this.value = value;
		this.suit = suit;
    }

    private static Card INSTANCE;

//	public static Card getInstance() {
//		if (INSTANCE == null) { INSTANCE = new Card(suit, value); }
//		return INSTANCE;
//    }
	@Override
	public String toString() {

		return suit + " " + value;
	}
}



enum Suit {
		HEARTS("Hjärter"),
		SPADES("Spader"),
		DIAMONDS("Ruter"),
		CLUBS("Klöver");

	Suit(String suit) {
	}

}

enum Value {
		ACE(11, "Ess"),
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
		KING(10, "Kung");

	Value(int i, String rank) {
//		this.rank = rank;
	}


}

