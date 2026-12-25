public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();
        deck.shuffle();

        Player anusha = new Player("Anusha", 1000);
        anusha.receiveCard(deck.deal());
        anusha.receiveCard(deck.deal());
        System.out.println(anusha.getHand());
    }
}
