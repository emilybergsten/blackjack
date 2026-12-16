import java.util.ArrayList;
import java.util.List;

public class Deck {
//    public int cardAmount = 52;
    List<Card> cards;
    public Card card;

    public Deck() {
        this.cards = new ArrayList<>();
        addCard();
    }
    
   public void addCard() {
        cards.clear();
        for (Suit suit : Suit.values()) {
            for (Value rank : Value.values()) {
                cards.add(new Card(suit, rank));
            }
        }
    }

    public List<Card> getCards() {
        return cards;
    }


}
