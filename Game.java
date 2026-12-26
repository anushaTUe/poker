import java.util.ArrayList;
import java.util.List;

public class Game {
    private Deck deck = new Deck();
    private final List<Player> playerList;
    private final List<Card> communityCards = new ArrayList<>();

    public Game(List<Player> playerList) {
        this.playerList = playerList;
        deck.shuffle();
    }

    public void dealHoleCards() {
        for (Player player : playerList) {
            player.receiveCard(deck.deal());
            player.receiveCard(deck.deal());
        }
        System.out.println("Hole cards dealt.");
    }

    public void dealCommunityCards(int count) {
        for (int j = 0; j < count; j++) {
            communityCards.add(deck.deal());
        }
        System.out.printf("%s community cards dealt. %n", count);
    }

    public void playHand() {
        // deal hole cards
        dealHoleCards();
        // flop: 3 community cards
        dealCommunityCards(3);
        // turn: 1 community card
        dealCommunityCards(1);
        // river: 1 community card
        dealCommunityCards(1);
    }

}
