import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private final List<Card> cards = new ArrayList<>();

    public Deck() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                cards.add(new Card(rank, suit));
            }
        }
        System.out.println(cards.size());
        System.out.println(cards);
    }

    public void shuffle() {
        Collections.shuffle(cards);
        System.out.println(cards);
    }

    public Card deal() {
        return cards.removeFirst();
    }

}
