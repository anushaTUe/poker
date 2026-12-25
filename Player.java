import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name;
    private int chips;
    private final List<Card> hand = new ArrayList<>();

    public Player(String name, int chips) {
        this.name = name;
        this.chips = chips;
    }

    public void receiveCard(Card card) {
        hand.add(card);
    }

    public List<Card> getHand() {
        return hand;
    }

    public int getChips() {
        return chips;
    }

    public void win(int amount) {
        chips = chips + amount;
    }

    public int bet(int amount) {
        if (amount < chips) {
            chips = chips - amount;
            System.out.printf("%s bet %s%n", name, amount);
            return amount;
        }

        int allIn = chips;
        chips = 0;
        System.out.printf("%s went ALL IN", name);
        return allIn;
    }

}
